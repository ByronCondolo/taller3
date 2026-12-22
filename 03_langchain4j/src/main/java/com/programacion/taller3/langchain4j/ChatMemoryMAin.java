package com.programacion.taller3.langchain4j;

import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.Result;
import dev.langchain4j.service.SystemMessage;

import java.util.Scanner;

@SystemMessage("Responde con parrafos cortos y claros. No hagas preguntas maximo un parrafo de 10 lineas.")
interface MiChat {
    Result<String> chat(String mensaje);
}

public class ChatMemoryMAin {
    static void main() {
        var chatModel = OpenAiChatModel.builder()
                .apiKey(ChatModelMain.KEY)
                .baseUrl(ChatModelMain.BASE_URL)
                .modelName(ChatModelMain.MODEL)
                .logRequests(true)
                .logResponses(true)
                .build();

        ChatMemory memory = MessageWindowChatMemory.builder()
                .maxMessages(10)
                .build();
        var chat = AiServices.builder(MiChat.class)
                .chatModel(chatModel)
                .chatMemory(memory)
                .build();

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("Mensaje: ");
            String mensaje = scanner.nextLine();
            if ("Exit".equalsIgnoreCase(mensaje)) {
                break;
            }
            Result<String> result = chat.chat(mensaje);
            var texto = "token:%s, contenido: %s".formatted(result.tokenUsage(),result.content());

            System.out.println("Asistente: " + texto);
        }
    }
}
