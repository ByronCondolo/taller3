package com.programacion.taller3.embeddings;


import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.model.embedding.onnx.OnnxEmbeddingModel;
import dev.langchain4j.model.embedding.onnx.PoolingMode;
import dev.langchain4j.model.output.Response;

import java.nio.file.Paths;

public class EmbeddingsModelMain {
    static void main() {
        var pathToTokenizer = Paths.get("C:\\Users\\fing.labcom\\Documents\\taller3Proyectos\\taller3\\modelos\\multilingual-e5-small.json");
        var pathToModel = Paths.get("C:\\Users\\fing.labcom\\Documents\\taller3Proyectos\\taller3\\modelos\\multilingual-e5-small.onnx");

        OnnxEmbeddingModel model = new OnnxEmbeddingModel(pathToModel,pathToTokenizer, PoolingMode.MEAN);
        var text = "Hola, como estas?";

        Response<Embedding> resp= model.embed(text);
        Embedding embedding = resp.content();

        System.out.println("Dimension del embedding: "+ embedding.dimension());
        System.out.println("Embbeding vector: "+ embedding.vectorAsList());
    }
}
