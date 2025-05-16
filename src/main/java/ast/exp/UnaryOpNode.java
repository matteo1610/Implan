package ast.exp;

import ast.type.BoolType;
import ast.type.ErrorType;
import ast.type.IntType;
import ast.type.Type;

public class UnaryOpNode extends ExpNode {
    private final String operator;
    private final ExpNode exp;

    public UnaryOpNode(String operator, ExpNode exp) {
        this.operator = operator;
        this.exp = exp;
    }

    public String getOperator() {
        return operator;
    }

    public ExpNode getExp() {
        return exp;
    }

    @Override
    public Type typeCheck() {
        Type t = exp.typeCheck();

        return switch (operator) {
            case "!" -> (t instanceof BoolType) ? new BoolType() : new ErrorType();
            case "-", "+" -> (t instanceof IntType) ? new IntType() : new ErrorType();
            default -> new ErrorType();
        };
    }


    @Override
    public String codeGeneration() {
        return "";
    }

    @Override
    public String toPrint(String indent) {
        return indent + "UnaryOpNode '" + operator + "'\n" +
                exp.toPrint(indent + "  ");
    }
}
