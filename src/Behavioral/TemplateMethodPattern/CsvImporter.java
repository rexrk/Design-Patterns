package Behavioral.TemplateMethodPattern;

public class CsvImporter extends DataImporter{

    @Override
    protected void readContent(String fileName) {
        System.out.println("Reading csv file: " + fileName);
    }

    @Override
    protected void analyzeContent(String fileName) {
        System.out.println("Analyzing csv file: " + fileName);
    }

}
