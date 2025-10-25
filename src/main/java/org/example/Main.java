package org.example;

import com.google.gson.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        JsonObject inputData = JsonParser.parseString(Files.readString(Paths.get("src/main/resources/input.json"))).getAsJsonObject();
        JsonArray graphs = inputData.getAsJsonArray("graphs");

        JsonArray results = new JsonArray();

        for (JsonElement g : graphs) {
            JsonObject graphObj = g.getAsJsonObject();
            int id = graphObj.get("id").getAsInt();

            List<String> nodes = new ArrayList<>();
            for (JsonElement n : graphObj.getAsJsonArray("nodes")) nodes.add(n.getAsString());

            List<Edge> edges = new ArrayList<>();
            for (JsonElement e : graphObj.getAsJsonArray("edges")) {
                JsonObject eo = e.getAsJsonObject();
                edges.add(new Edge(eo.get("from").getAsString(), eo.get("to").getAsString(), eo.get("weight").getAsInt()));
            }

            Graph graph = new Graph(nodes, edges);
            MSTResult prim = PrimAlgorithm.findMST(graph);
            MSTResult kruskal = KruskalAlgorithm.findMST(graph);

            JsonObject resultObj = new JsonObject();
            resultObj.addProperty("graph_id", id);

            JsonObject inputStats = new JsonObject();
            inputStats.addProperty("vertices", nodes.size());
            inputStats.addProperty("edges", edges.size());
            resultObj.add("input_stats", inputStats);

            resultObj.add("prim", gson.toJsonTree(prim));
            resultObj.add("kruskal", gson.toJsonTree(kruskal));
            results.add(resultObj);
        }

        JsonObject output = new JsonObject();
        output.add("results", results);
        Files.writeString(Paths.get("src/main/resources/output.json"), gson.toJson(output));

        System.out.println("✅ Results saved to output.json");
    }
}
