////Deepseek
//package com.genius.SpringAIDemo;
//
//import org.springframework.ai.chat.client.ChatClient;
//import org.springframework.ai.ollama.OllamaChatModel;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/api/ollama")
//@CrossOrigin("*")
//public class HelloController {
//
//    private ChatClient chatClient;
//
//    public HelloController(ChatClient.Builder chatClient) {
//            this.chatClient = chatClient.build();
//    }
//    @GetMapping("/{message}")
//    public ResponseEntity<String> getAnswer(@PathVariable String message){
//            String response = chatClient.prompt(message).call().content();
//            return ResponseEntity.ok(response);
//    }
//}
