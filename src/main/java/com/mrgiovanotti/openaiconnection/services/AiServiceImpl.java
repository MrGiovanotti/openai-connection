package com.mrgiovanotti.openaiconnection.services;

import java.util.Map;
import java.util.Objects;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.stereotype.Service;

@Service
public class AiServiceImpl implements AiService {

  public final ChatClient chatClient;
  private static final String RULE = "Responde siempre en alemán y en una sola línea.";

  public AiServiceImpl(ChatClient.Builder chatClientBuilder) {
    chatClient = chatClientBuilder.build();
  }

  @Override
  public String greeting(String message) {
    return chatClient
        .prompt()
        .user(message)
        .system(RULE)
        .call()
        .content();
  }

  @Override
  public String chat(String prompt) {
    return chatClient
        .prompt()
        .user(prompt)
        .call()
        .content();
  }

  @Override
  public String explainCode(String code) {
    String prompt = "Explica el código línea por línea: {code}";
    PromptTemplate promptTemplate = new PromptTemplate(prompt);
    String userPrompt = promptTemplate.render(Map.of("code", code));

    return chatClient
        .prompt()
        .system("Eres un profesor de programación.")
        .user(userPrompt)
        .call()
        .content();
  }

  @Override
  public Map<String, Object> chatMetadata(String prompt) {
    ChatResponse chatResponse = chatClient.prompt().user(prompt).call().chatResponse();

    assert chatResponse != null;
    return Map.of("answer", Objects.requireNonNull(
            Objects.requireNonNull(chatResponse.getResult()).getOutput().getText()),
        "metadata", chatResponse.getMetadata());
  }
}
