package ast.exp;

import ast.type.IntType;
import ast.type.Type;

public class IntNode extends ExpNode {
    private final int value;

    public IntNode(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    @Override
    public Type typeCheck() {
        return new IntType();
    }

    @Override
    public String codeGeneration() {
        return "";
    }

    @Override
    public String toPrint(String indent) {
        return indent + "IntNode " + value + "\n";
    }
}
