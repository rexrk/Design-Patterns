package Structural.AdapterPattern;

public class Main {
    public static void main(String[] args) {

        HindiProcessor processor =
                new LLMAdapter(new EnglishLLM());

        String response = processor.processHindi("Namaste");

        System.out.println(response);
    }
}