package com.programacion.taller3.langchain4j;

import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.model.openai.OpenAiStreamingChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

record Persona(String nombre, String edad, String telefono) {
}

interface Extraer {
    @UserMessage("Extrae la informacion de contacto de la siguiente informacion: {{texto}}")
    Persona extraerPersona(@V("texto") String texto);
}


public class StrucuredOutputMain {
    static void main() {
        var chatModel = OpenAiChatModel.builder()
                .apiKey(ChatModelMain.KEY)
                .baseUrl(ChatModelMain.BASE_URL)
                .modelName(ChatModelMain.MODEL)
                .logRequests(true)
                .logResponses(true)
                .build();
        var extraer = AiServices.builder(Extraer.class)
                .chatModel(chatModel)
                .build();

        var texto = """
        Mi nombre es Juan, tengo 30 años y mi número de teléfono es 123456789.
        """;
        var persona = extraer.extraerPersona(texto);

        System.out.println(persona);
    }
}
