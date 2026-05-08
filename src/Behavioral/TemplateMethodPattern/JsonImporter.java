package Behavioral.TemplateMethodPattern;

public class JsonImporter extends DataImporter{
    @Override
    protected void readContent(String fileName) {
        System.out.println("Reading json file: " + fileName);
    }

    @Override
    protected void analyzeContent(String fileName) {
        System.out.println("Analyzing json file: " + fileName);
    }
}
