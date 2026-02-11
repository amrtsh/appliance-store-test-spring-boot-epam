package com.epam.rd.autocode.assessment.appliances.service;

import com.epam.rd.autocode.assessment.appliances.dto.response.OrderResponseDto;
import com.epam.rd.autocode.assessment.appliances.model.OrderRow;
import com.epam.rd.autocode.assessment.appliances.model.Orders;

import java.math.BigDecimal;
import java.util.List;

public interface OrderService {
    List<Orders> getAllOrdersByClientEmail(int page, int size, String sortBy, String email);

    List<Orders> getAllOrders(int page, int size, String sortBy);

    List<OrderRow> getAllByCartId(Long cartId);

    List<OrderResponseDto> getOrdersByClient(Long clientId);

    Orders createOrder(String clientEmail);

    void updateStatusById(String email, Long id, Orders.Status status);

    void deleteOrder(Long id);

    void addApplianceToOrder(Long orderId, Long applianceId, int numbers, BigDecimal price);
}
