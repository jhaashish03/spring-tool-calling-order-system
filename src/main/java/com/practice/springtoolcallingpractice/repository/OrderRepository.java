package com.practice.springtoolcallingpractice.repository;

import com.practice.springtoolcallingpractice.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.history.RevisionRepository;

import java.util.UUID;

public interface OrderRepository extends JpaRepository<Order, UUID>,
    RevisionRepository<Order, UUID, Integer> {

}
