package ast.exp;

import ast.type.BoolType;
import ast.type.Type;

public class BoolNode extends ExpNode {
    private final boolean value;

    public BoolNode(boolean value) {
        this.value = value;
    }

    public boolean isValue() {
        return value;
    }

    @Override
    public Type typeCheck() {
        return new BoolType();
    }

    @Override
    public String codeGeneration() {
        return "";
    }

    @Override
    public String toPrint(String indent) {
        return indent + "BoolNode " + value + "\n";
    }
}
