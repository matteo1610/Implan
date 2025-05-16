package ast.stm;

import ast.dec.DecNode;
import ast.exp.ExpNode;
import ast.type.Type;

import java.util.List;

public class BlockNode extends StmNode {
    private final List<DecNode> decs;
    private final List<StmNode> stms;
    private final ExpNode retExp;

    public BlockNode(List<DecNode> decs, List<StmNode> stms) {
        this.decs = decs;
        this.stms = stms;
        this.retExp = null;
    }

    public BlockNode(List<DecNode> decs, List<StmNode> stms, ExpNode retExp) {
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

    public ExpNode getRetExp() {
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
        return indent + "BlockNode\n" +
                decs.stream().map(d -> d.toPrint(indent + "  ")).reduce("", String::concat) +
                stms.stream().map(s -> s.toPrint(indent + "  ")).reduce("", String::concat) +
                (retExp != null ? retExp.toPrint(indent + "  ") : "");
    }
}
