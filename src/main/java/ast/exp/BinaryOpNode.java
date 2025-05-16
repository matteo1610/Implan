package ast.exp;

import ast.type.BoolType;
import ast.type.ErrorType;
import ast.type.IntType;
import ast.type.Type;

public class BinaryOpNode extends ExpNode {
    private final String operator;
    private final ExpNode left;
    private final ExpNode right;

    public BinaryOpNode(String operator, ExpNode left, ExpNode right) {
        this.operator = operator;
        this.left = left;
        this.right = right;
    }

    public String getOperator() {
        return operator;
    }

    public ExpNode getLeft() {
        return left;
    }

    public ExpNode getRight() {
        return right;
    }

    @Override
    public Type typeCheck() {
        Type leftType = left.typeCheck();
        Type rightType = right.typeCheck();

        if (!leftType.getClass().equals(rightType.getClass())) return new ErrorType();

        return switch (operator) {
            case "+", "-", "*", "/" -> (leftType instanceof IntType) ? new IntType() : new ErrorType();
            case "==", "!=", "<", "<=", ">", ">=" -> (leftType instanceof IntType) ? new BoolType() : new ErrorType();
            case "&&", "||" -> (leftType instanceof BoolType) ? new BoolType() : new ErrorType();
            default -> new ErrorType();
        };
    }

    @Override
    public String codeGeneration() {
        return "";
    }

    @Override
    public String toPrint(String indent) {
        return indent + "BinaryOpNode '" + operator + "'\n" +
                left.toPrint(indent + "  ") +
                right.toPrint(indent + "  ");
    }
}
