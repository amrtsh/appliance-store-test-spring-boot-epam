package com.epam.rd.autocode.assessment.appliances.repository;

import com.epam.rd.autocode.assessment.appliances.model.OrderRow;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRowRepository extends JpaRepository<OrderRow, Long> {
    Optional<OrderRow> findByCartIdAndApplianceId(Long cartId, Long applianceId);

    List<OrderRow> getAllByCartId(Long cartId);

    void deleteByOrderId(Long id);
}
