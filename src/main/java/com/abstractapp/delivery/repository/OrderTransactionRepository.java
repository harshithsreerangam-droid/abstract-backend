package com.abstractapp.delivery.repository;

import com.abstractapp.delivery.model.OrderTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderTransactionRepository extends JpaRepository<OrderTransaction, Long> {
    List<OrderTransaction> findByUserId(Long userId);
}
