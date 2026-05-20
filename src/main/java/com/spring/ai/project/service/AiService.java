package com.spring.ai.project.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;


@Service
public class AiService {


    private final ChatClient chatClient;

    public AiService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public String askToAi(String prompt, String model) {

        return chatClient.prompt()
                .user(prompt)
                .options(ChatOptions.builder()
                        .model(model)
                        .build())
                .call()
                .content();
    }

   //**** Configuration for Hugging Face API (commented out for now) ****

//    private final RestTemplate restTemplate = new RestTemplate();
//
//    private final String API_URL = "https://router.huggingface.co/v1/chat/completions";
//    private final String API_KEY = System.getenv("HUGGINGFACE_API_KEY");
//
//    public String askToAi(String prompt) {
//
//        HttpHeaders headers = new HttpHeaders();
//        headers.setBearerAuth(API_KEY);
//        headers.setContentType(MediaType.APPLICATION_JSON);
//
//        Map<String, Object> body = new HashMap<>();
//        body.put("model", "meta-llama/Meta-Llama-3-8B-Instruct");
//
//        List<Map<String, String>> messages = new ArrayList<>();
//        messages.add(Map.of("role", "user", "content", prompt));
//
//        body.put("messages", messages);
//
//        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);
//
//        ResponseEntity<Map> response = restTemplate.postForEntity(API_URL, request, Map.class);
//
//        return ((Map) ((List) response.getBody().get("choices")).get(0)).get("message").toString();
//    }
}
