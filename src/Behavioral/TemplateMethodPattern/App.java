package Behavioral.TemplateMethodPattern;

public class App {
    public static void main(String[] args) {
        DataImporter csvImporter = new CsvImporter();
        csvImporter.importData("users.csv");

        DataImporter jsonImporter = new JsonImporter();
        jsonImporter.importData("users.json");

    }
}
