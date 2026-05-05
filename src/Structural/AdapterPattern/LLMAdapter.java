package Structural.AdapterPattern;

public class LLMAdapter implements HindiProcessor {

    private final EnglishLLM llm;

    public LLMAdapter(EnglishLLM llm) {
        this.llm = llm;
    }

    @Override
    public String processHindi(String input) {

        // Step 1: Hindi → English
        String englishInput = translateToEnglish(input);

        // Step 2: Call LLM
        String englishResponse = llm.processEnglish(englishInput);

        // Step 3: English → Hindi
        return translateToHindi(englishResponse);
    }

    private String translateToEnglish(String hindi) {
        return "[Translated to English] " + hindi;
    }

    private String translateToHindi(String english) {
        return "[Translated to Hindi] " + english;
    }
}