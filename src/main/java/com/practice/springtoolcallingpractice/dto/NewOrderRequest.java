package com.practice.springtoolcallingpractice.dto;

import jakarta.persistence.Column;
import lombok.*;
import org.springframework.stereotype.Service;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class NewOrderRequest {

  private String productId;
  private String userId;

  private Integer quantity;
}
