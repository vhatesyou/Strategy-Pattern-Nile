package edu.pitt.se;

public class PatientDataStrategy implements DataProcessingStrategy {

    
    public String process(String text) {
        if (text == null || text.isBlank() || !text.contains("Name") || !text.contains("Conition)) {
            return "Invalid patient record: missing required 'Name' or 'Condition' field.";
        }

// Anonymize name (naive)
 String result = text.replaceAll("Name: [A-Za-z ]+", "Name: *****");

return "[PATIENT] " + result;
    }
}
