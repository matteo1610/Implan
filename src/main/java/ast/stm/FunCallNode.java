package ast.stm;

import ast.exp.ExpNode;
import ast.type.Type;

import java.util.List;

public class FunCallNode extends StmNode {
    private final String id;
    private final List<ExpNode> args;

    public FunCallNode(String id, List<ExpNode> args) {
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
        return indent + "FunCallStmNode " + id + "\n" +
                args.stream().map(a -> a.toPrint(indent + "  ")).reduce("", String::concat);
    }
}
