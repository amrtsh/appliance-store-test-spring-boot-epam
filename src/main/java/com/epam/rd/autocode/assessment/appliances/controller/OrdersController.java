package com.epam.rd.autocode.assessment.appliances.controller;

import com.epam.rd.autocode.assessment.appliances.dto.response.OrderResponseDto;
import com.epam.rd.autocode.assessment.appliances.model.Orders;
import com.epam.rd.autocode.assessment.appliances.service.ClientService;
import com.epam.rd.autocode.assessment.appliances.service.OrderService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping("/order")
public class OrdersController {
    private final OrderService orderService;
    private final ClientService clientService;

    public OrdersController(OrderService orderService,
                            ClientService clientService) {
        this.orderService = orderService;
        this.clientService = clientService;
    }

    @GetMapping("/orders")
    public String viewOrders(@AuthenticationPrincipal User user,
                             @RequestParam(defaultValue = "0") int page,
                             @RequestParam(defaultValue = "15") int size,
                             @RequestParam(defaultValue = "id") String sort,
                             Model model) {
        List<Orders> orders;

        if (clientService.findClientByEmail(user.getUsername()).isPresent()) {
            orders = orderService.getAllOrdersByClientEmail(page, size, sort, user.getUsername());
        } else {
            orders = orderService.getAllOrders(page, size, sort);
        }

        model.addAttribute("orders", orders);
        orders.forEach(o -> {
            System.out.println("Order ID: " + o.getId());
            System.out.println("OrderRows:");
            if (o.getOrderRowSet() != null) {
                o.getOrderRowSet().forEach(row -> {
                    System.out.println("- " + row.getAppliance().getName() + " x " + row.getNumber());
                });
            } else {
                System.out.println("- no rows");
            }
        });

        BigDecimal totalPrice = orders.stream()
                .map(Orders::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        model.addAttribute("totalPrice", totalPrice);

        return "order/orders";
    }

    @GetMapping("/orders/by-client")
    public String getClientOrders(@RequestParam Long clientId, Model model) {
        List<OrderResponseDto> orders = orderService.getOrdersByClient(clientId);
        model.addAttribute("orders", orders);
        return "order/orders";
    }

    @DeleteMapping("/{id}/delete")
    public String deleteOrder(@PathVariable("id") Long id) {
        orderService.deleteOrder(id);
        return "redirect:/order/orders";
    }

    @PatchMapping("/{id}/status")
    public String updateOrderStatusById(@AuthenticationPrincipal User user,
                                        @PathVariable Long id,
                                        @RequestParam Orders.Status status) {
        String email = user.getUsername();
        orderService.updateStatusById(email, id, status);
        return "redirect:/order/orders";
    }
}
