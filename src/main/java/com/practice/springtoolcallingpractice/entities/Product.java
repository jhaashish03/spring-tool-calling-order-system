package com.practice.springtoolcallingpractice.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.envers.Audited;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.util.UUID;

@Table(name = "product_table")
@Audited
@Entity
@EnableJpaAuditing
@Getter
@Setter@AllArgsConstructor@NoArgsConstructor
public class Product extends AuditableEntity{

  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  @Column(nullable = false)
  private UUID id;

  @Column(name = "PRODUCT_NAME")
  private String productName;

  @Column(name = "PRODUCT_PRICE")
  private Double productPrice;

  @Column(name = "PRODUCT_QUANTITY")
  private Integer productQuantity;

}
