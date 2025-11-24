package com.practice.springtoolcallingpractice.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.envers.Audited;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.util.UUID;

@Table(name = "chat_table")
@Audited
@Entity
@EnableJpaAuditing@Getter@Setter@AllArgsConstructor
@NoArgsConstructor
public class ChatTable extends AuditableEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  @Column(nullable = false)
  private UUID id;

  @Column(name = "user_id")
  private String userId;
}
