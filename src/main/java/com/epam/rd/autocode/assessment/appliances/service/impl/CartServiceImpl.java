package com.epam.rd.autocode.assessment.appliances.service.impl;

import com.epam.rd.autocode.assessment.appliances.model.Appliance;
import com.epam.rd.autocode.assessment.appliances.model.Cart;
import com.epam.rd.autocode.assessment.appliances.model.Client;
import com.epam.rd.autocode.assessment.appliances.model.OrderRow;
import com.epam.rd.autocode.assessment.appliances.repository.ApplianceRepository;
import com.epam.rd.autocode.assessment.appliances.repository.CartRepository;
import com.epam.rd.autocode.assessment.appliances.repository.ClientRepository;
import com.epam.rd.autocode.assessment.appliances.repository.OrderRowRepository;
import com.epam.rd.autocode.assessment.appliances.service.CartService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.annotation.ApplicationScope;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

@Service
@ApplicationScope
public class CartServiceImpl implements CartService {

    private final ApplianceRepository applianceRepository;
    private final ClientRepository clientRepository;
    private final CartRepository cartRepository;
    private final OrderRowRepository orderRowRepository;

    @Autowired
    public CartServiceImpl(ApplianceRepository applianceRepository,
                           ClientRepository clientRepository,
                           CartRepository cartRepository,
                           OrderRowRepository orderRowRepository) {
        this.applianceRepository = applianceRepository;
        this.clientRepository = clientRepository;
        this.cartRepository = cartRepository;
        this.orderRowRepository = orderRowRepository;
    }

    @Override
    public Cart getCartByClientId(Long clientId) {
        return cartRepository.findCartWithOrderRowsByClientId(clientId)
                .orElse(null);
    }

    @Transactional
    @Override
    public Cart addApplianceToCart(String email, Long applianceId) {
        Appliance appliance = applianceRepository.findById(applianceId).orElseThrow(EntityNotFoundException::new);
        Client client = clientRepository.findClientByEmail(email).orElseThrow(EntityNotFoundException::new);
        Long clientId = client.getId();
        Cart cart = getCartByClientId(clientId);

        if (cart == null) {
            cart = new Cart();
            cart.setClient(client);
            cart.setOrderRows(new HashSet<>());
            cart = cartRepository.save(cart);

            OrderRow orderRow = new OrderRow();
            orderRow.setAppliance(appliance);
            orderRow.setNumber(1L);
            orderRow.setAmount(appliance.getPrice());
            orderRow.setCart(cart);

            orderRowRepository.save(orderRow);
            cart.getOrderRows().add(orderRow);
        } else {
            OrderRow orderRow = orderRowRepository
                    .findByCartIdAndApplianceId(cart.getId(), applianceId)
                    .orElse(null);

            if (orderRow != null) {
                orderRow.setNumber(orderRow.getNumber() + 1);
                BigDecimal amount = appliance.getPrice().multiply(BigDecimal.valueOf(orderRow.getNumber()));
                orderRow.setAmount(amount);
                orderRowRepository.save(orderRow);
            } else {
                orderRow = new OrderRow();
                orderRow.setAppliance(appliance);
                orderRow.setNumber(1L);
                orderRow.setAmount(appliance.getPrice());
                orderRow.setCart(cart);

                orderRowRepository.save(orderRow);
                cart.getOrderRows().add(orderRow);
            }
        }

        return cartRepository.findById(cart.getId()).orElseThrow();
    }

    @Override
    public OrderRow increaseNumber(Long orderRowId) {
        OrderRow orderRow = orderRowRepository.findById(orderRowId).orElseThrow(EntityNotFoundException::new);
        Long rowNumber = orderRow.getNumber();
        orderRow.setNumber(rowNumber + 1);
        Appliance appliance = orderRow.getAppliance();
        BigDecimal amount = appliance.getPrice().multiply(BigDecimal.valueOf(orderRow.getNumber()));
        orderRow.setAmount(amount);
        return orderRowRepository.save(orderRow);
    }

    @Override
    public OrderRow decreaseNumber(Long orderRowId) {
        OrderRow orderRow = orderRowRepository.findById(orderRowId).orElseThrow(EntityNotFoundException::new);
        Long rowNumber = orderRow.getNumber();
        orderRow.setNumber(rowNumber - 1);
        Appliance appliance = orderRow.getAppliance();
        BigDecimal amount = appliance.getPrice().multiply(BigDecimal.valueOf(orderRow.getNumber()));
        orderRow.setAmount(amount);
        return orderRowRepository.save(orderRow);
    }

    @Override
    public void deleteRow(Long orderRowId) {
        orderRowRepository.deleteById(orderRowId);
    }

    @Override
    public BigDecimal getTotalPrice(Cart cart) {
        if (cart == null) {
            return BigDecimal.ZERO;
        }

        List<OrderRow> freshOrderRows = orderRowRepository.getAllByCartId(cart.getId());

        if (freshOrderRows == null || freshOrderRows.isEmpty()) {
            return BigDecimal.ZERO;
        }

        return freshOrderRows.stream()
                .map(OrderRow::getAmount)
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    public void deleteCart(Long id) {
        cartRepository.deleteById(id);
    }
}
