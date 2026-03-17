import java.io.*;
import java.util.Random;

public class DataGenerator {
    public static void main(String[] args) {
        String folderName = "input_data";
        File dir = new File(folderName);
        if (!dir.exists()) dir.mkdir(); // Создаем папку, если её нет

        Random rand = new Random();
        int minEdges = 100;
        int maxEdges = 10000;
        int numFiles = 100;

        int step = (maxEdges - minEdges) / (numFiles - 1);

        for (int i = 0; i < numFiles; i++) {
            int E = minEdges + (i * step);
            int V = 100;
            String fileName = folderName + "/test_" + (i + 1) + "_edges_" + E + ".txt";

            try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
                writer.println(V + " " + E);

                for (int j = 0; j < E; j++) {
                    int v1 = rand.nextInt(V);
                    int v2 = rand.nextInt(V);
                    int weight = rand.nextInt(100) + 1;
                    writer.println(v1 + " " + v2 + " " + weight);
                }
                System.out.println("Создан файл: " + fileName);
            } catch (IOException e) {
                System.out.println("Ошибка при записи файла: " + e.getMessage());
            }
        }
    }
}
