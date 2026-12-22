package com.programacion.taller3.langchain4j.utils;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

@SystemMessage("""
Eres un asistente de programación que responde preguntas sobre  programacion y desarrollo de software. Tu objetivo es proporcionar respuestas claras, 
concisas y útiles a las preguntas planteadas por los usuarios. 
Evita dar explicaciones largas o irrelevantes, 
y enfócate en brindar información precisa y práctica
Si no sabes la respuesta a una pregunta, responde con "No sé" en lugar de inventar información.
responde maximo en un parrafo de 5 lineas,
Utiliza español latino para las respuestas""")
public interface AsistenteLegal {
    String responderPregunta(String pregunta);

    @UserMessage("""
            Responde la pregunta {{pregunta}}
            si no sabes la respuesta, utiliza el contexto proporcionado
            CONTEXTO:
            {{contexto}}
            """)
    String consultar(@V("pregunta") String pregunta, @V("contexto") String contexto);

}
