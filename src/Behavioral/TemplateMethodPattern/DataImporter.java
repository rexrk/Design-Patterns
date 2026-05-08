package Behavioral.TemplateMethodPattern;

public abstract class DataImporter {
    public final void importData(String fileName) {
        boolean validateFile = validateFile(fileName);
        if (validateFile) {
            String fileExtension = parseFileExtension(fileName);

            if(!fileExtension.equalsIgnoreCase("json") && !fileExtension.equalsIgnoreCase("csv")) {
                System.out.println("Invalid file extension: " + fileExtension);
                return;
            }

            readContent(fileName);
            analyzeContent(fileName);
            return;
        }

        System.out.println("File corrupted");
    }

    private boolean validateFile(String fileName){
        System.out.println("Validating file: " + fileName);
        return !fileName.isBlank();
    }

    private String parseFileExtension(String fileName) {
        return fileName.split("\\.")[1].trim();
    }

    protected abstract void readContent(String fileName);

    protected abstract void analyzeContent(String fileName);
}
