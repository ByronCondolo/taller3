package com.programacion.taller3.embeddings;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.onnx.OnnxEmbeddingModel;
import dev.langchain4j.model.embedding.onnx.PoolingMode;
import dev.langchain4j.store.embedding.EmbeddingSearchRequest;
import dev.langchain4j.store.embedding.EmbeddingSearchResult;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;

import java.nio.file.Paths;
import java.util.List;

public class IbNeniruEmbedding {
    static void main() {
        var pathToTokenizer = Paths.get("C:\\Users\\fing.labcom\\Documents\\taller3Proyectos\\taller3\\modelos\\multilingual-e5-small.json");
        var pathToModel = Paths.get("C:\\Users\\fing.labcom\\Documents\\taller3Proyectos\\taller3\\modelos\\multilingual-e5-small.onnx");

        OnnxEmbeddingModel model = new OnnxEmbeddingModel(pathToModel,pathToTokenizer, PoolingMode.MEAN);

        var docmentos = List.of(
                "Java es un lenguaje de programación orientado a objetos",
                "Phyton es un lenguaje popular en inteligencia artificial",
                "Los embeddings representan texto como vectores"
        );

        InMemoryEmbeddingStore<TextSegment> store = new InMemoryEmbeddingStore<>();


        docmentos.forEach(it ->{
            String key = "doc-"+(store.size()+1);
            var embedding = model.embed(it);
            store.add(key,embedding.content(),TextSegment.from(it));
        });

        var consulta = "programacion orientada a objetos";
        var searchQuerry = EmbeddingSearchRequest.builder()
                .queryEmbedding(model.embed(consulta).content())
                .maxResults(2)
                .build();
        EmbeddingSearchResult<TextSegment> searchResult = store.search(searchQuerry);

        for (var it:searchResult.matches() ){
            System.out.printf("Score: %.4f - %s%n",it.score(), it.embedded().text());
        }


    }
}
