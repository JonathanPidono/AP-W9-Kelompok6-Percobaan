package ooodriver;

public class TransformationResult {
    private final String type;
    private final String description;

    public TransformationResult(String type, String description) {
        this.type        = type;
        this.description = description;
    }

    public String getType() { 
        return type; 
    }

    public String getDescription() { 
        return description; 
    }
}