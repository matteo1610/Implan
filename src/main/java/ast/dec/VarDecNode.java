package ast.dec;

import ast.exp.ExpNode;
import ast.type.VoidType;
import ast.type.ErrorType;
import ast.type.Type;

public class VarDecNode extends DecNode {
    private final String id;
    private final Type type;
    private final ExpNode exp;

    public VarDecNode(String id, Type type, ExpNode exp) {
        this.id = id;
        this.type = type;
        this.exp = exp;
    }

    public String getId() {
        return id;
    }

    public Type getType() {
        return type;
    }

    public ExpNode getExp() {
        return exp;
    }

    @Override
    public Type typeCheck() {
        Type expType = exp.typeCheck();
        if (!type.getClass().equals(expType.getClass())) return new ErrorType();
        return new VoidType();
    }

    @Override
    public String codeGeneration() {
        return null;
    }

    @Override
    public String toPrint(String indent) {
        return indent + "Var: " + id + ": " +
                type.toPrint("") +
                exp.toPrint(indent + "  ");
    }
}
