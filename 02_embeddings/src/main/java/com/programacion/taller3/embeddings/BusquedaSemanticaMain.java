package com.programacion.taller3.embeddings;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.model.embedding.onnx.OnnxEmbeddingModel;
import dev.langchain4j.model.embedding.onnx.PoolingMode;
import dev.langchain4j.model.output.Response;
import dev.langchain4j.store.embedding.CosineSimilarity;

import java.nio.file.Paths;
import java.util.List;

public class BusquedaSemanticaMain {

    static void main() {
        var pathToTokenizer = Paths.get("C:\\Users\\fing.labcom\\Documents\\taller3Proyectos\\taller3\\modelos\\multilingual-e5-small.json");
        var pathToModel = Paths.get("C:\\Users\\fing.labcom\\Documents\\taller3Proyectos\\taller3\\modelos\\multilingual-e5-small.onnx");

        OnnxEmbeddingModel model = new OnnxEmbeddingModel(pathToModel,pathToTokenizer, PoolingMode.MEAN);

        var docmentos = List.of(
                "Java es un lenguaje de programación orientado a objetos",
                "Phyton es un lenguaje popular en inteligencia artificial",
                "Los embeddings representan texto como vectores"
        );

        List<Embedding> embeddings = docmentos.stream().map(model::embed)
                .map(Response::content)
                .toList();
        var consulta = "Programacion para IA";
        var embeddingConsulta = model.embed(consulta).content();

        int index = 0;
        int mejorIndice = 0;
        double mejorScore = -1.0;
        for (var it:embeddings){
            double score = CosineSimilarity.between(embeddingConsulta,it);

            System.out.printf("Documento %d - Similitud %.4f%n",index,score);
            if (score>mejorScore){
                mejorIndice = index;
                mejorScore = score;
            }
            index++;
        }
        System.out.printf("Mejor resultado: [%d] - [%s%n]",mejorIndice,docmentos.get(mejorIndice));
        System.out.println("Similitud: "+mejorScore);

    }
}
