package ast.dec;

import ast.ParamNode;
import ast.exp.ExpNode;
import ast.stm.StmNode;
import ast.type.Type;

import java.util.List;

public class FunDecNode extends DecNode {
    private final String id;
    private final Type returnType;
    private final List<ParamNode> params;
    private final List<DecNode> localDecs;
    private final List<StmNode> bodyStms;
    private final ExpNode returnExp;

    public FunDecNode(String id, Type returnType, List<ParamNode> params, List<DecNode> localDecs,
                      List<StmNode> bodyStms, ExpNode returnExp) {
        this.id = id;
        this.returnType = returnType;
        this.params = params;
        this.localDecs = localDecs;
        this.bodyStms = bodyStms;
        this.returnExp = returnExp;
    }

    public String getId() {
        return id;
    }

    public Type getReturnType() {
        return returnType;
    }

    public List<ParamNode> getParams() {
        return params;
    }

    public List<DecNode> getLocalDecs() {
        return localDecs;
    }

    public List<StmNode> getBodyStms() {
        return bodyStms;
    }

    public ExpNode getReturnExp() {
        return returnExp;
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
        return indent + "FunDecNode " + id + "\n" +
                returnType.toPrint(indent + "  ") +
                params.stream().map(p -> p.toPrint(indent + "  ")).reduce("", String::concat) +
                localDecs.stream().map(d -> d.toPrint(indent + "  ")).reduce("", String::concat) +
                bodyStms.stream().map(s -> s.toPrint(indent + "  ")).reduce("", String::concat) +
                (returnExp != null ? returnExp.toPrint(indent + "  ") : "");
    }
}
