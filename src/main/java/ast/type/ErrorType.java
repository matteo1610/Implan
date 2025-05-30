package ast.type;

public class ErrorType extends Type{
    private final String message;

    public ErrorType(String message) {
        this.message = message;
        System.out.println(message);
    }

    @Override
    public String toPrint(String s) {
        return s + "Error: " + message + "\n";
    }
}
