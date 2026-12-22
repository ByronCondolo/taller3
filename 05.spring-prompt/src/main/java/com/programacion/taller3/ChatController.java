package com.programacion.taller3;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.client.advisor.ToolCallingAdvisor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.*;

@RestController
public class ChatController {

    final ChatClient chatClient;

    @Value("classpath:/prompts/system-prompt.st")
    Resource systemPromt;

    @Value("classpath:/prompts/user-prompt.st")
    Resource userPromt;



    public ChatController(ChatClient.Builder builder) {

        this.chatClient = builder.defaultAdvisors(
                new SimpleLoggerAdvisor()
        ).build();
    }

    @PostMapping("/chat")
    public String Chat(@RequestBody ChatRequest request) {
     return chatClient.prompt()
             .system(SystemSpec -> SystemSpec
                     .text(systemPromt)
             )
             .user(
                     userSpec->userSpec
                             .text(userPromt)
                             .param("pregunta", request.message())
             )
             .call()
             .content();
       }








}
