package ast;

import java.util.ArrayList;
import java.util.List;

public class ProgNode extends Node {
    private final List<Node> decls;
    private final List<Node> stms;
    private final Node retExp;

    public ProgNode(List<Node> decls, List<Node> stms, Node retExp) {
        this.decls = decls;
        this.stms = stms;
        this.retExp = retExp;
    }

    @Override
    public Type typeCheck() {
        for (Node d : decls) d.typeCheck();
        for (Node s : stms) s.typeCheck();
        return retExp.typeCheck();
    }

    @Override
    public String codeGeneration() {
        return "";
    }

    @Override
    public String toPrint(String indent) {
        StringBuilder sb = new StringBuilder(indent + "Prog\n");
        for (Node d : decls) sb.append(d.toPrint(indent + "  "));
        for (Node s : stms) sb.append(s.toPrint(indent + "  "));
        sb.append(retExp.toPrint(indent + "  "));
        return sb.toString();
    }
}
