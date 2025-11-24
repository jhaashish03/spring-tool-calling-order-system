package com.practice.springtoolcallingpractice.repository;

import com.practice.springtoolcallingpractice.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.history.RevisionRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;
@Repository
public interface ProductRepository extends JpaRepository<Product, UUID>,
    RevisionRepository<Product, UUID, Integer> {

}
