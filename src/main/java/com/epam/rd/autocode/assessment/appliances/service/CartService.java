package com.epam.rd.autocode.assessment.appliances.service;

import com.epam.rd.autocode.assessment.appliances.model.Cart;
import com.epam.rd.autocode.assessment.appliances.model.OrderRow;

import java.math.BigDecimal;
import java.util.List;

public interface CartService {
    Cart addApplianceToCart(String email, Long applianceId);

    BigDecimal getTotalPrice(Cart cart);

    Cart getCartByClientId(Long clientId);

    OrderRow increaseNumber(Long orderRowId);

    OrderRow decreaseNumber(Long orderRowId);

    void deleteRow(Long orderRowId);

    void deleteCart(Long id);
}
