package com.practice.springtoolcallingpractice.dto;

import lombok.*;

@Builder@Setter@Getter@AllArgsConstructor@NoArgsConstructor
public class ChatResponse {

  private String response;
  private String status;

}
