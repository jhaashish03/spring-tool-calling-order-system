package com.practice.springtoolcallingpractice.config;

import org.hibernate.type.descriptor.jdbc.internal.JdbcLiteralFormatterCharacterData;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.memory.repository.jdbc.JdbcChatMemoryRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class BeansConfig {

  private final JdbcChatMemoryRepository jdbcChatMemoryRepository;

  public BeansConfig(JdbcChatMemoryRepository jdbcChatMemoryRepository) {
    this.jdbcChatMemoryRepository = jdbcChatMemoryRepository;
  }
  @Bean
  ChatClient chatClient(ChatClient.Builder builder, DataSource dataSource){
    ChatMemory chatMemory= MessageWindowChatMemory
        .builder().chatMemoryRepository(jdbcChatMemoryRepository).
        maxMessages(10).
        build();
    return builder.defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build()).defaultSystem(
        """
            You are smart shopping assistant performing actions like showing products to the 
            user, taking order and canceling the order like stuffs.
            """).build();
  }
}
