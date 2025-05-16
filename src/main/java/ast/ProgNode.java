package ast;

import ast.dec.DecNode;
import ast.stm.StmNode;
import ast.type.Type;

import java.util.List;

public class ProgNode implements Node {
    private final List<DecNode> decs;
    private final List<StmNode> stms;
    private final Node retExp;

    public ProgNode(List<DecNode> decs, List<StmNode> stms, Node retExp) {
        this.decs = decs;
        this.stms = stms;
        this.retExp = retExp;
    }

    public List<DecNode> getDecs() {
        return decs;
    }

    public List<StmNode> getStms() {
        return stms;
    }

    public Node getRetExp() {
        return retExp;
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
        return indent + "Prog\n" +
                decs.stream().map(d -> d.toPrint(indent + "  ")).reduce("", String::concat) +
                stms.stream().map(s -> s.toPrint(indent + "  ")).reduce("", String::concat) +
                retExp.toPrint(indent + "  ");
    }
}
