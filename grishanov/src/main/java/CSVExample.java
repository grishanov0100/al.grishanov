import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class CSVExample {

    public static class AppData {
        private String[] header;
        private int[][] data;

        public AppData(String[] header, int[][] data) {
            this.header = header;
            this.data = data;
        }

        // Геттеры для заголовка и данных
        public String[] getHeader() {
            return header;
        }

        public int[][] getData() {
            return data;
        }
    }

    public static class CSVHandler {
        public void save(AppData appData, String filePath) throws IOException {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
                // Сохранение заголовка
                writer.write(String.join(";", appData.getHeader()));
                writer.newLine();

                // Сохранение данных
                for (int[] row : appData.getData()) {
                    StringBuilder rowString = new StringBuilder();
                    for (int value : row) {
                        rowString.append(value).append(";");
                    }
                    // Убираем последний разделитель
                    rowString.setLength(rowString.length() - 1);
                    writer.write(rowString.toString());
                    writer.newLine();
                }
            }
        }
    }

    public static class CSVLoader {
        public AppData load(String filePath) throws IOException {
            try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
                // Читаем заголовок
                String headerLine = reader.readLine();
                String[] header = headerLine.split(";");

                String line;
                List<int[]> dataList = new ArrayList<>();

                // Читаем данные
                while ((line = reader.readLine()) != null) {
                    String[] values = line.split(";");
                    int[] rowData = new int[values.length];

                    for (int i = 0; i < values.length; i++) {
                        rowData[i] = Integer.parseInt(values[i].trim());
                    }
                    dataList.add(rowData);
                }

                // Преобразуем список в массив
                int[][] data = new int[dataList.size()][];
                dataList.toArray(data);

                return new AppData(header, data);
            }
        }
    }

    public static void main(String[] args) {
        try {
            // Создание данных
            String[] header = {"ID", "Value1", "Value2"};
            int[][] data = {
                    {1, 100, 200},
                    {2, 150, 250},
                    {3, 200, 300}
            };

            AppData appData = new AppData(header, data);
            CSVHandler csvHandler = new CSVHandler();
            String filePath = "data.csv";

            // Сохранение данных в CSV файл
            csvHandler.save(appData, filePath);
            System.out.println("Данные успешно сохранены в " + filePath);

            // Загрузка данных из CSV файла
            CSVLoader csvLoader = new CSVLoader();
            AppData loadedData = csvLoader.load(filePath);
            System.out.println("Данные успешно загружены из " + filePath);

            // Вывод загруженных данных
            System.out.println("Заголовки: " + String.join(", ", loadedData.getHeader()));
            for (int[] row : loadedData.getData()) {
                System.out.println(Arrays.toString(row));
            }

        } catch (IOException e) {
            System.err.println("Ошибка при работе с файлом: " + e.getMessage());
        }
    }
}
