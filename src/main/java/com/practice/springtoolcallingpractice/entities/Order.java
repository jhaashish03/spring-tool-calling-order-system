package com.practice.springtoolcallingpractice.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.envers.Audited;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.util.UUID;

@Table(name = "order_table")
@Audited
@Entity
@EnableJpaAuditing
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor@Builder
public class Order extends AuditableEntity{

  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  @Column(nullable = false)
  private UUID id;

  @Column(name = "USER_ID")
  private String userId;

  @Column(name = "PRODUCT_ID")
  private String productId;

  @Column(name = "QUANTITY")
  private Integer quantity;

  @Column(name = "TOTAL_PRICE")
  private Double totalPrice;
}
