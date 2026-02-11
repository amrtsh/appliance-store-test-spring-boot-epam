package com.epam.rd.autocode.assessment.appliances.controller;

import com.epam.rd.autocode.assessment.appliances.dto.response.ClientResponseDto;
import com.epam.rd.autocode.assessment.appliances.model.Cart;
import com.epam.rd.autocode.assessment.appliances.model.OrderRow;
import com.epam.rd.autocode.assessment.appliances.repository.CartRepository;
import com.epam.rd.autocode.assessment.appliances.service.CartService;
import com.epam.rd.autocode.assessment.appliances.service.ClientService;
import com.epam.rd.autocode.assessment.appliances.service.OrderService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {
    @Autowired
    private final CartService cartService;
    @Autowired
    private final CartRepository cartRepository;
    @Autowired
    private final ClientService clientService;
    @Autowired
    private final OrderService orderService;

    @PostMapping("/add")
    public String addToCart(@AuthenticationPrincipal User user,
                            @RequestParam Long applianceId,
                            RedirectAttributes redirectAttributes) {
        String email = user.getUsername();
        Cart cart = cartService.addApplianceToCart(email, applianceId);
        Long clientId = cart.getClient().getId();
        redirectAttributes.addAttribute("clientId", clientId);
        return "redirect:/";
    }

    @GetMapping("/view")
    public String viewCart(@AuthenticationPrincipal User user, Model model) {
        ClientResponseDto client = clientService.findClientByEmail(user.getUsername())
                .orElseThrow(EntityNotFoundException::new);

        Cart cart = cartRepository.findCartWithOrderRowsByClientId(client.id())
                .orElseThrow(EntityNotFoundException::new);

        List<OrderRow> orderRows = orderService.getAllByCartId(cart.getId());

        model.addAttribute("orderRows", orderRows);
        model.addAttribute("cartId", cart.getId());
        model.addAttribute("totalPrice", cartService.getTotalPrice(cart));
        return "cart";
    }

    @PatchMapping("/edit-item/decrease")
    public String decreaseNumber(@RequestParam("orderRowId") Long orderRowId) {
        cartService.decreaseNumber(orderRowId);
        return "redirect:/cart/view";
    }

    @PatchMapping("/edit-item/increase")
    public String increaseNumber(@RequestParam("orderRowId") Long orderRowId) {
        cartService.increaseNumber(orderRowId);
        return "redirect:/cart/view";
    }

    @DeleteMapping("/delete-item")
    public String deleteOrderRow(@RequestParam("orderRowId") Long orderRowId) {
        cartService.deleteRow(orderRowId);
        return "redirect:/cart/view";
    }

    @PostMapping("/submit")
    public String createOrder(@AuthenticationPrincipal User user) {
        System.out.println("User from SecurityContext: " + user);
        if (user == null) {
            return "redirect:/login";
        }
        String email = user.getUsername();
        orderService.createOrder(email);
        return "redirect:/order/orders";
    }

    @PostMapping("/{id}/delete")
    public String deleteCart(@PathVariable Long id) {
        cartService.deleteCart(id);
        return "redirect:/order/orders";
    }
}
