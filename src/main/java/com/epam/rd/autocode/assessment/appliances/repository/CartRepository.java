package com.epam.rd.autocode.assessment.appliances.repository;

import com.epam.rd.autocode.assessment.appliances.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {
    @Query("SELECT c FROM Cart c LEFT JOIN FETCH c.orderRows WHERE c.client.id = :clientId")
    Optional<Cart> findCartWithOrderRowsByClientId(Long clientId);

    List<Cart> getAllByClientId(Long clientId);

    Optional<Cart> getCartByClientId(Long clientId);
}
