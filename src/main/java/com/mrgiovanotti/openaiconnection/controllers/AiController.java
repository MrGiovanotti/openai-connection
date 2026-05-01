package com.mrgiovanotti.openaiconnection.controllers;

import com.mrgiovanotti.openaiconnection.services.AiService;
import jakarta.websocket.server.PathParam;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AiController {

  public final AiService aiService;

  @GetMapping("/greeting")
  public String greeting(@PathParam("message") String message) {
    return aiService.greeting(message);
  }

  @PostMapping("/chat")
  public String chat(@RequestBody String prompt) {
    return aiService.chat(prompt);
  }

  @PostMapping("/explain")
  public  String explainCode(@RequestBody String code) {
    return aiService.explainCode(code);
  }

  @PostMapping("/chat-metadata")
  public Map<String, Object> chatMetadata(@RequestBody String prompt) {
    return aiService.chatMetadata(prompt);
  }

}
