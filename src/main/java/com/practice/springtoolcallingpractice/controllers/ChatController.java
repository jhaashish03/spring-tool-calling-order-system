package com.practice.springtoolcallingpractice.controllers;

import com.practice.springtoolcallingpractice.config.ApplicationTools;
import com.practice.springtoolcallingpractice.dto.ChatResponse;
import com.practice.springtoolcallingpractice.service.ChatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyEmitter;

@RestController
@RequestMapping("/chat")
public class ChatController {


  private final ChatService chatService;

  public ChatController(ChatService chatService) {
    this.chatService = chatService;
  }

  @PostMapping
  public ResponseEntity<ChatResponse> chat(@RequestParam String message, @RequestParam(required = false) String conversationId){
    return ResponseEntity.ok(chatService.chat(conversationId,message));
  }
}
