package com.programacion.taller3.langchain4j;

import dev.langchain4j.agent.tool.Tool;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.SystemMessage;

import java.time.LocalDateTime;


class MisHerramientas {
    @Tool("Obtiene la fecha y hora actual")
    public String obtenerFechaHora() {
        return LocalDateTime.now().toString();
    }

    @Tool("Estudiantes de la carrera de computacion")
    public String obtenerEstudiantes() {
        return "Juan, María, Pedro, Ana";
    }
}

interface MiAsistente {
    @SystemMessage("""
    Eres un asistente util. 
    Utiliza las herramientas disponibles para responder a las preguntas de los usuarios
    """)
    String chat(String message);
}



public class FunctionCallingMain {
    public static void main() {
        var chatModel = OpenAiChatModel.builder()
                .apiKey(ChatModelMain.KEY)
                .baseUrl(ChatModelMain.BASE_URL)
                .modelName(ChatModelMain.MODEL)
                .modelName(ChatModelMain.MODEL)
                .logRequests(true)
                .logResponses(true)
                .build();

        var aistente = AiServices.builder(MiAsistente.class)
                .chatModel(chatModel)
                .tools(new MisHerramientas())
                .build();
        var respuesta = aistente.chat("¿Dame la lista de los estudiantes de computacion y ordenalos de mayor a menor?");

        System.out.println(respuesta);

    }
}
