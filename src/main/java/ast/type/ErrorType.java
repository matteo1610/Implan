package ast.type;

public class ErrorType extends Type{
    private final String message;

    public ErrorType(String message) {
        this.message = message;
    }

    @Override
    public String toPrint(String s) {
        return s + "Error: " + message + "\n";
    }
}
