package ast;

import ast.dec.DecNode;
import ast.dec.FunDecNode;
import ast.stm.StmNode;
import ast.type.ErrorType;
import ast.type.FunctionType;
import ast.type.Type;
import semanticAnalysis.*;
import vm.SimpLanlib;

import java.util.ArrayList;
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

    @Override
    public List<SemanticError> checkSemantics(SymbolTable symbolTable, int nesting) {
        return SemanticUtils.checkSemanticsBlock(decs, stms, retExp, symbolTable, nesting, false);
    }

    @Override
    public Type typeCheck() {
        Type errorType = TypeCheckUtils.typeCheckDeclarationsAndStatements(decs, stms);
        if (errorType != null) {
            return errorType;
        }

        return retExp.typeCheck();
    }

    @Override
    public String codeGeneration() {
        StringBuilder code = new StringBuilder();
        code.append("// stack init\n")
                .append("move SP FP\n")
                .append("pushr FP\n")
                .append("move SP AL\n")
                .append("pushr AL\n\n");

        decs.forEach(dec -> code.append(dec.codeGeneration()));
        stms.forEach(stm -> code.append(stm.codeGeneration()));
        code.append(retExp.codeGeneration());

        int stackFrameSize = decs.size() + 2; // +2 for FP and AL
        code.append("//clearing stack\n")
                .append("addi SP ").append(stackFrameSize).append("\n")
                .append("halt\n")
                .append(SimpLanlib.getCode());

        return code.toString();
    }

    @Override
    public String toPrint(String indent) {
        return indent + "Prog\n" +
                decs.stream().map(d -> d.toPrint(indent + "  ")).reduce("", String::concat) +
                stms.stream().map(s -> s.toPrint(indent + "  ")).reduce("", String::concat) +
                retExp.toPrint(indent + "  ");
    }
}
