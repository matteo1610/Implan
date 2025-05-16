package ast.exp;

import ast.Node;
import ast.type.BoolType;
import ast.type.ErrorType;
import ast.type.Type;

public class IfExpNode extends ExpNode {
    private final ExpNode guard;
    private final Node thenBranch;
    private final Node elseBranch;

    public IfExpNode(ExpNode guard, Node thenBranch, Node elseBranch) {
        this.guard = guard;
        this.thenBranch = thenBranch;
        this.elseBranch = elseBranch;
    }

    public ExpNode getGuard() {
        return guard;
    }

    public Node getThenBranch() {
        return thenBranch;
    }

    public Node getElseBranch() {
        return elseBranch;
    }

    @Override
    public Type typeCheck() {
        Type guardType = guard.typeCheck();
        if (!(guardType instanceof BoolType)) return new ErrorType();

        Type thenType = thenBranch.typeCheck();
        Type elseType = elseBranch.typeCheck();

        if (thenType.getClass().equals(elseType.getClass())) return thenType;

        return new ErrorType();
    }

    @Override
    public String codeGeneration() {
        return "";
    }

    @Override
    public String toPrint(String indent) {
        return indent + "IfExpNode\n" +
                guard.toPrint(indent + "  ") +
                thenBranch.toPrint(indent + "  ") +
                elseBranch.toPrint(indent + "  ");
    }
}
