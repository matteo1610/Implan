package ast.stm;

import ast.exp.ExpNode;
import ast.type.Type;

public class IfNode extends StmNode {
    private final ExpNode condition;
    private final StmNode thenBranch;
    private final StmNode elseBranch;

    public IfNode(ExpNode condition, StmNode thenBranch, StmNode elseBranch) {
        this.condition = condition;
        this.thenBranch = thenBranch;
        this.elseBranch = elseBranch;
    }

    public IfNode(ExpNode condition, StmNode thenBranch) {
        this.condition = condition;
        this.thenBranch = thenBranch;
        this.elseBranch = null;
    }

    public ExpNode getCondition() {
        return condition;
    }

    public StmNode getThenBranch() {
        return thenBranch;
    }

    public StmNode getElseBranch() {
        return elseBranch;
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
        return indent + "IfElseNode\n" +
                condition.toPrint(indent + "  ") +
                thenBranch.toPrint(indent + "  ") +
                (elseBranch != null ? elseBranch.toPrint(indent + "  ") : "");
    }
}
