package com.practice.springtoolcallingpractice.service;

import com.practice.springtoolcallingpractice.config.ApplicationTools;
import com.practice.springtoolcallingpractice.dto.ChatResponse;
import com.practice.springtoolcallingpractice.entities.ChatTable;
import com.practice.springtoolcallingpractice.repository.ChatTableRepository;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.openai.api.OpenAiApi;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ChatService {

  private final ChatClient chatClient;
  private final ChatTableRepository chatTableRepository;
  private final ApplicationTools applicationTools;

  public ChatService(
      ChatClient chatClient, ChatTableRepository chatTableRepository,
      ApplicationTools applicationTools
  ) {
    this.chatClient = chatClient;
    this.chatTableRepository = chatTableRepository;
    this.applicationTools = applicationTools;
  }

  public ChatResponse chat(String conversationId, String userMessage) {
    if (conversationId == null) {
      ChatTable chatTable = chatTableRepository.saveAndFlush(new ChatTable(null, "UNKNOWN"));
      conversationId = chatTable.getId().toString();
    } else {
      if (chatTableRepository.findById(UUID.fromString(conversationId)).isEmpty()) {
        ChatTable chatTable = chatTableRepository.saveAndFlush(new ChatTable(null, "UNKNOWN"));
        conversationId = chatTable.getId().toString();
      }
    }
    String finalConversationId = conversationId;
    return ChatResponse.builder().response(chatClient.prompt(userMessage)
        .tools(applicationTools)
        .advisors(advisorSpec -> advisorSpec.param(ChatMemory.CONVERSATION_ID, finalConversationId))
        .call().content()).status("Success").build();

  }

}
