package com.programacion.taller3.langchain4j.utils;

import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.chat.response.PartialResponse;
import dev.langchain4j.model.chat.response.PartialResponseContext;
import dev.langchain4j.model.chat.response.StreamingChatResponseHandler;

import java.util.concurrent.atomic.AtomicInteger;

public class MyStreamingChatResponseHandler implements StreamingChatResponseHandler {

    final private AtomicInteger count;

    public MyStreamingChatResponseHandler(AtomicInteger count) {
        this.count = count;
    }

    @Override
    public void onPartialResponse(PartialResponse partialResponse, PartialResponseContext context) {
        System.out.printf("%s", partialResponse);
        System.out.println();
    }

    @Override
    public void onCompleteResponse(ChatResponse completeResponse) {
        System.out.println();
        System.out.println("Streaming completed successfully.");
        count.getAndDecrement();
    }

    @Override
    public void onError(Throwable error) {
        System.err.println("Error occurred during streaming: " + error.getMessage());
        error.printStackTrace();
    }
}
