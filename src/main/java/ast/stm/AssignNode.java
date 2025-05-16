package ast.stm;

import ast.exp.ExpNode;
import ast.type.Type;

public class AssignNode extends StmNode {
    private final String id;
    private final ExpNode exp;

    public AssignNode(String id, ExpNode exp) {
        this.id = id;
        this.exp = exp;
    }

    public String getId() {
        return id;
    }

    public ExpNode getExp() {
        return exp;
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
        return indent + "Assign: " + id + "\n" +
                exp.toPrint(indent + "  ");
    }
}
