package semanticAnalysis;

public record SemanticError(String message) {
    @Override
    public String toString() {
        return message;
    }
}
