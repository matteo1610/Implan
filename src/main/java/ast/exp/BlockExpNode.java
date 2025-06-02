package ast.exp;

import ast.dec.DecNode;
import ast.stm.StmNode;
import ast.type.Type;
import semanticAnalysis.*;

import java.util.List;

public class BlockExpNode extends ExpNode {
    private final List<DecNode> decs;
    private final List<StmNode> stms;
    private final ExpNode retExp;

    public BlockExpNode(List<DecNode> decs, List<StmNode> stms, ExpNode retExp) {
        this.decs = decs;
        this.stms = stms;
        this.retExp = retExp;
    }

    @Override
    public List<SemanticError> checkSemantics(SymbolTable symbolTable, int nesting) {
        return SemanticUtils.checkSemanticsBlock(decs, stms, retExp, symbolTable, nesting, true);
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

        code.append("// block prologue\n")
                .append("pushr FP\n")
                .append("pushr AL\n");
        // declarations
        decs.forEach(dec -> code.append(dec.codeGeneration()));

        code.append("move SP FP\n")
                .append("addi FP ").append(decs.size() + 2).append("\n")  // +2 for FP and AL
                .append("move FP AL\n")
                .append("subi AL 1\n");
        // statements
        stms.forEach(stm -> code.append(stm.codeGeneration()));
        // return expression
        code.append(retExp.codeGeneration());
        // epilogue
        code.append("// block epilogue\n")
                .append("addi SP ").append(decs.size()).append("\n")
                .append("popr AL\n")
                .append("popr FP\n");

        return code.toString();
    }

    @Override
    public String toPrint(String indent) {
        return indent + "BlockNode\n" +
                decs.stream().map(d -> d.toPrint(indent + "  ")).reduce("", String::concat) +
                stms.stream().map(s -> s.toPrint(indent + "  ")).reduce("", String::concat) +
                (retExp != null ? retExp.toPrint(indent + "  ") : "");
    }
}
