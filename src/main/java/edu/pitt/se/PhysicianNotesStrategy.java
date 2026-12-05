package edu.pitt.se;

public class PhysicianNotesStrategy implements DataProcessingStrategy {

    public String process(String text) {
        if (text == null || text.isBlank()) {
            return "Invalid physician notes: input text is empty.";
        }

        String result = text;

        // Replace filler words
        result = result.replace(" uhm", "");
        result = result.replace(" basically", "");

        // Expand on abbreviations
        result = result.replace("pt", "patient");
        result = result.replace("bp", "blood pressure");

        return "[NOTES] " + result;
    }
}
