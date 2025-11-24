package com.practice.springtoolcallingpractice.repository;

import com.practice.springtoolcallingpractice.entities.ChatTable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.history.RevisionRepository;

import java.util.UUID;

public interface ChatTableRepository extends JpaRepository<ChatTable, UUID>,
    RevisionRepository<ChatTable, UUID, Integer> {

}
