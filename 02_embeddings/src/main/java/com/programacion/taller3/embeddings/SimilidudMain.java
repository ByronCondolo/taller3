package com.programacion.taller3.embeddings;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.model.embedding.onnx.OnnxEmbeddingModel;
import dev.langchain4j.model.embedding.onnx.PoolingMode;
import dev.langchain4j.store.embedding.CosineSimilarity;

import java.nio.file.Paths;

public class SimilidudMain {
    static void main() {
        var pathToTokenizer = Paths.get("C:\\Users\\fing.labcom\\Documents\\taller3Proyectos\\taller3\\modelos\\multilingual-e5-small.json");
        var pathToModel = Paths.get("C:\\Users\\fing.labcom\\Documents\\taller3Proyectos\\taller3\\modelos\\multilingual-e5-small.onnx");

        OnnxEmbeddingModel model = new OnnxEmbeddingModel(pathToModel,pathToTokenizer, PoolingMode.MEAN);

        var embedding1 = model.embed("cola morada con pan de muertos todos los 31").content();
        var embedding2 = model.embed("canino todos los dias por san juan ").content();
        var embedding3 = model.embed("clima de quito es muy variable").content();

        //calcula la similitud de cada uno de los vectores
        double sim1_2 = CosineSimilarity.between(embedding1,embedding2);
        double sim1_3 = CosineSimilarity.between(embedding1,embedding3);
        double sim2_3 = CosineSimilarity.between(embedding2,embedding3);

        System.out.println("Similitud 1 - 2: " + sim1_2);
        System.out.println("Similitud 1 - 3: " + sim1_3);
        System.out.println("Similitud 2 - 3: " + sim2_3);


    }
}
