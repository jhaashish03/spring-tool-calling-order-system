package com.practice.springtoolcallingpractice.dto;

import jakarta.persistence.Column;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class NewOrderResponse {

  private String orderId;
  private String productId;
  private Integer quantity;
  private Double totalPrice;
  private String successMessage;
  private String errorMessage;
}
