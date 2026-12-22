package com.programacion.taller3.langchain4j;

import dev.langchain4j.model.openai.OpenAiChatModel;

public class ChatModelMain {


    final  static  String BASE_URL = "https://api.groq.com/openai/v1";

    final  static  String KEY = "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";
    final  static  String MODEL = "qwen/qwen3.8-27b";
    //final  static  String MODEL = "openai/gpt-oss-20b";


    static void main() {
        OpenAiChatModel chatModel = OpenAiChatModel.builder()
                .baseUrl(BASE_URL)
                .apiKey(KEY)
                .modelName(MODEL)
                .logRequests(true)
                .logResponses(true)
                .build();

        var response = chatModel.chat("que es un modelo de lenguaje?");
        System.out.println(response);


    }
}
