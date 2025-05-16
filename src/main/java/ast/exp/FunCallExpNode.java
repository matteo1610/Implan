package ast.exp;

import ast.type.Type;

import java.util.List;

public class FunCallExpNode extends ExpNode {
    private final String id;
    private final List<ExpNode> args;

    public FunCallExpNode(String id, List<ExpNode> args) {
        this.id = id;
        this.args = args;
    }

    public String getId() {
        return id;
    }

    public List<ExpNode> getArgs() {
        return args;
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
        return indent + "FunCallExpNode " + id + "\n" +
                args.stream().map(a -> a.toPrint(indent + "  ")).reduce("", String::concat);
    }
}
