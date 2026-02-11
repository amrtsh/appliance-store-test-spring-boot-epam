package com.epam.rd.autocode.assessment.appliances.service.impl;

import com.epam.rd.autocode.assessment.appliances.dto.response.OrderResponseDto;
import com.epam.rd.autocode.assessment.appliances.mapper.OrderMapper;
import com.epam.rd.autocode.assessment.appliances.model.Appliance;
import com.epam.rd.autocode.assessment.appliances.model.Cart;
import com.epam.rd.autocode.assessment.appliances.model.Client;
import com.epam.rd.autocode.assessment.appliances.model.Employee;
import com.epam.rd.autocode.assessment.appliances.model.OrderRow;
import com.epam.rd.autocode.assessment.appliances.model.Orders;
import com.epam.rd.autocode.assessment.appliances.repository.ApplianceRepository;
import com.epam.rd.autocode.assessment.appliances.repository.CartRepository;
import com.epam.rd.autocode.assessment.appliances.repository.ClientRepository;
import com.epam.rd.autocode.assessment.appliances.repository.EmployeeRepository;
import com.epam.rd.autocode.assessment.appliances.repository.OrderRowRepository;
import com.epam.rd.autocode.assessment.appliances.repository.OrdersRepository;
import com.epam.rd.autocode.assessment.appliances.service.OrderService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.context.annotation.ApplicationScope;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

@Service
@ApplicationScope
public class OrderServiceImpl implements OrderService {
    @Autowired
    private OrdersRepository ordersRepository;
    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private ClientRepository clientRepository;
    @Autowired
    private ApplianceRepository applianceRepository;
    @Autowired
    private OrderRowRepository orderRowRepository;
    @Autowired
    private CartRepository cartRepository;
    @Autowired
    private EmailService emailService;

    @Override
    public List<Orders> getAllOrdersByClientEmail(@RequestParam(defaultValue = "0") int page,
                                                  @RequestParam(defaultValue = "15") int size,
                                                  @RequestParam(defaultValue = "id") String sortBy,
                                                  String email) {
        Client client = clientRepository.findClientByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("Client not found"));

        return ordersRepository.findAllByClientId(client.getId());
    }

    @Override
    public List<Orders> getAllOrders(@RequestParam(defaultValue = "0") int page,
                                     @RequestParam(defaultValue = "15") int size,
                                     @RequestParam(defaultValue = "id") String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).ascending());
        List<Orders> orders = ordersRepository.findAll(pageable)
                .stream()
                .toList();
        return orders;

    }

    @Override
    public List<OrderRow> getAllByCartId(Long cartId) {
        return orderRowRepository.getAllByCartId(cartId);
    }

    @Override
    public List<OrderResponseDto> getOrdersByClient(Long clientId) {
        return ordersRepository.findAllByClientId(clientId)
                .stream()
                .map(OrderMapper::domainToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public Orders createOrder(String clientEmail) {
        Client client = clientRepository.findClientByEmail(clientEmail)
                .orElseThrow(EntityNotFoundException::new);

        Cart cart = cartRepository.getCartByClientId(client.getId())
                .orElseThrow(EntityNotFoundException::new);

        List<OrderRow> orderRows = orderRowRepository.getAllByCartId(cart.getId());

        Orders orders = new Orders();
        orders.setClient(client);
        orders.setStatus(Orders.Status.CREATED);
        orders.setOrderRowSet(new HashSet<>());

        for (OrderRow orderRow : orderRows) {
            orderRow.setOrder(orders);
            orderRow.setCart(null);
            orders.getOrderRowSet().add(orderRow);
        }

        Orders savedOrder = ordersRepository.save(orders);

        cartRepository.deleteById(cart.getId());

        return savedOrder;
    }


    @Override
    public void updateStatusById(String email, Long id, Orders.Status status) {
        Orders order = ordersRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Order not found"));
        Employee employee = employeeRepository.findEmployeeByEmail(email).orElseThrow(EntityNotFoundException::new);
        order.setEmployee(employee);
        order.setStatus(status);

        ordersRepository.save(order);
    }

    @Transactional
    @Override
    public void deleteOrder(Long id) {
        Orders order = ordersRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Order not found with ID: " + id));

        String clientEmail = order.getClient().getEmail();
        Long orderId = order.getId();
        orderRowRepository.deleteByOrderId(id);
        ordersRepository.deleteById(id);
        emailService.sendOrderDeletedEmail(clientEmail, orderId);
    }

    @Override
    public void addApplianceToOrder(Long orderId, Long applianceId, int numbers, BigDecimal price) {
        Appliance appliance = applianceRepository.findById(applianceId)
                .orElseThrow(() -> new EntityNotFoundException("Appliance not found"));
        appliance.setPrice(price);
        Orders order = ordersRepository.findById(orderId)
                .orElseThrow(() -> new EntityNotFoundException("Order not found"));
        OrderRow orderRow = OrderRow.builder()
                .appliance(appliance)
                .number((long) numbers)
                .amount(price.multiply(BigDecimal.valueOf(numbers)))
                .order(order)
                .build();
        if (order.getOrderRowSet() == null) {
            order.setOrderRowSet(new HashSet<>());
        }
        order.getOrderRowSet().add(orderRow);
        ordersRepository.save(order);
    }
}
