package com.taller3;

import com.graphbuilder.geom.PointFactory;
import io.qdrant.client.*;
import io.qdrant.client.grpc.Points;
import org.springframework.ai.document.Document;
import org.springframework.ai.document.MetadataMode;
import org.springframework.ai.embedding.Embedding;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.embedding.EmbeddingRequest;
import org.springframework.ai.embedding.EmbeddingResponse;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.transformers.TransformersEmbeddingModel;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@SpringBootApplication
public class SpringAiRag {
    public static void main(String[] args) {
        SpringApplication.run(SpringAiRag.class, args);
    }

    @Bean
    public CommandLineRunner runner() {
        return args -> {
            System.out.println("Spring Boot application started successfully!");
            Resource pdf = new FileSystemResource(
                    "C:/Users/SumonPB/Desktop/UNI/10mo/Taller/2023-10-24-INSTRUCTIVO GENERAL DE TITULACIÓN DE GRADO-signed.pdf"
            );

            if (!pdf.exists()) {
                System.err.println("No se encontró el archivo: " + pdf.getFilename());
                return;
            }

            TikaDocumentReader reader = new TikaDocumentReader(pdf);
            List<Document> documents = reader.get();

            if (documents.isEmpty()) {
                System.out.println("No documents extracted from PDF.");
                return;
            }

            TokenTextSplitter splitter = TokenTextSplitter.builder()
                    .withChunkSize(300)
                    .build();

            List<Document> customChunks = splitter.apply(documents);
            System.out.println("Number of custom chunks created: " + customChunks.size());
            System.out.println();
//
//            if (!customChunks.isEmpty()) {
//                Document chunk0 = customChunks.get(0);
//                System.out.println("Chunk 0 content:");
//                System.out.println(chunk0.getText());
//                System.out.println(chunk0.getMetadata());
//            }

         customChunks.get(0).getMetadata().forEach((key, value) -> System.out.println(key + ": " + value));
           var chunk0 = customChunks.get(0);

           //base vectorial
            QdrantClient client = new QdrantClient(
                    QdrantGrpcClient.newBuilder("localhost", 6334, false).build());

            //
            try(TransformersEmbeddingModel embeddingModel = new TransformersEmbeddingModel(MetadataMode.ALL)) {
               embeddingModel.setModelResource("classpath:models/model.onnx");
               embeddingModel.setTokenizerResource("classpath:models/tokenizer.json");
               embeddingModel.afterPropertiesSet();
               var textos = customChunks.stream().map(Document::getText).toList();



               EmbeddingRequest request = new EmbeddingRequest(textos,null);
                EmbeddingResponse response = embeddingModel.call(request);
                //Embedding embeddings = response.getResults().getFirst();
                System.out.println("Number of embeddings generated: " + response.getResults().size());
                int index = 1;
                for (var it:response.getResults()){
                    var vector = it.getOutput();
                    System.out.println("Embedding vector for chunk: " + Arrays.toString(vector));
                    System.out.println();
                    var puntos = List.of(
                            Points.PointStruct.newBuilder()
                                    .setId(PointIdFactory.id(index))
                                    .setVectors(VectorsFactory.vectors(vector))
                                    .putAllPayload(Map.of(
                                            "text", ValueFactory.value(textos.get(index-1))
                                    ))
                                    .build()
                    );
                    client.upsertAsync(
                            "test-rag",puntos
                    );
                    index++;
                }
                //System.out.println(embeddings.getMetadata());
                //System.out.println(embeddings.getOutput().length);
                //System.out.println("embedding vector for chunk 0: " + Arrays.toString(embeddings.getOutput()));


           }
        };
    }
}