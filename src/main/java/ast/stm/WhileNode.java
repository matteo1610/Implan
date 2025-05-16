package ast.stm;

import ast.exp.ExpNode;
import ast.type.Type;

public class WhileNode extends StmNode {
    private final ExpNode condition;
    private final StmNode body;

    public WhileNode(ExpNode condition, StmNode body) {
        this.condition = condition;
        this.body = body;
    }

    public ExpNode getCondition() {
        return condition;
    }

    public StmNode getBody() {
        return body;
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
        return indent + "WhileNode\n" +
                condition.toPrint(indent + "  ") +
                body.toPrint(indent + "  ");
    }
}
