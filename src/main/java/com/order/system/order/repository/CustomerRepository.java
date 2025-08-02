package com.order.system.order.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.order.system.order.entity.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
}