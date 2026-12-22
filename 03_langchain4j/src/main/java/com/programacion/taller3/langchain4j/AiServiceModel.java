package com.programacion.taller3.langchain4j;

import com.programacion.taller3.langchain4j.utils.AsistenteLegal;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;

public class AiServiceModel {
    static void main() {
        var chatModel = OpenAiChatModel.builder()
                .apiKey(ChatModelMain.KEY)
                .baseUrl(ChatModelMain.BASE_URL)
                .modelName(ChatModelMain.MODEL)
                .logRequests(true)
                .build();

        var asistente = AiServices.create(AsistenteLegal.class, chatModel);
        var respuesta = asistente.responderPregunta("¿Cuál es langchain4j?");
        System.out.println(respuesta);
        System.out.println("---------------------------------------------------");
        String contexto = """
                Para obtener el título de grado en la Universidad Central del Ecuador, los estudiantes deben cumplir con los siguientes requisitos:
                1. Haber aprobado todas las asignaturas del plan de estudios correspondiente a la carrera.
                2. Haber cumplido con el número de créditos requeridos para la obtención del                 título de grado.
                3. No tener deudas pendientes con la universidad.
                4. Haber presentado la solicitud de titulación en los plazos establecidos.
                """;


        var respuesta2 = asistente.consultar("¿cuales son los requisitos de titulacion de la universidad central del ecuador?", contexto);
        System.out.println(respuesta2);
    }

}
