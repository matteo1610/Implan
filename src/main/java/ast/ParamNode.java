package ast;

import ast.type.Type;

public class ParamNode implements Node {
    private final String id;
    private final Type type;
    // TODO: nella fase semantica potremmo aver bisogno di offset e nestingLevel

    public ParamNode(String id, Type type) {
        this.id = id;
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public Type getType() {
        return type;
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
        return indent + "ParamNode " + id + ": " +
                type.toPrint( "  ");
    }
}
