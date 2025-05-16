package ast.exp;

import ast.type.Type;

public class IdNode extends ExpNode {
    private final String id;

    public IdNode(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    @Override
    public Type typeCheck() {
        return null;
    }

    @Override
    public String codeGeneration() {
        return "";
    }

    @Override
    public String toPrint(String indent) {
        return indent + "IdNode " + id + "\n";
    }
}
