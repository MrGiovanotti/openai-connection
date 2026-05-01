package com.mrgiovanotti.openaiconnection.services;

import java.util.Map;

public interface AiService {

  String greeting(String message);

  String chat(String prompt);

  String explainCode(String code);

  Map<String, Object> chatMetadata(String prompt);

}
