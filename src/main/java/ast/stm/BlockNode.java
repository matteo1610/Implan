package ast.stm;

import ast.ParamNode;
import ast.dec.DecNode;
import ast.dec.FunDecNode;
import ast.type.ErrorType;
import ast.type.FunctionType;
import ast.type.Type;
import ast.type.VoidType;
import semanticAnalysis.*;
import vm.SimpLanlib;

import java.util.ArrayList;
import java.util.List;

public class BlockNode extends StmNode {
    private final List<DecNode> decs;
    private final List<StmNode> stms;

    public BlockNode(List<DecNode> decs, List<StmNode> stms) {
        this.decs = decs;
        this.stms = stms;
    }

    @Override
    public List<SemanticError> checkSemantics(SymbolTable symbolTable, int nesting) {
        return SemanticUtils.checkSemanticsBlock(decs, stms, null, symbolTable, nesting, true);
    }

    @Override
    public Type typeCheck() {
        Type errorType = TypeCheckUtils.typeCheckDeclarationsAndStatements(decs, stms);
        if (errorType != null) {
            return errorType;
        }

        return new VoidType();
    }

    @Override
    public String codeGeneration() {
        StringBuilder code = new StringBuilder();
        //nel caso dei blocchi utilizziamo solo l'access link per fare riferimento alla catena statica
        code.append("pushr AL\n");
        // generate code for local declarations
        decs.forEach(dec -> code.append(dec.codeGeneration()));

        code.append("move SP AL\n")
                .append("addi AL ").append(decs.size() + 1).append("\n");
        // generate code for statements
        stms.forEach(stm -> code.append(stm.codeGeneration()));
        // restore stack and frame pointer
        code.append("addi SP ").append(decs.size()).append("\n")
                .append("popr AL\n");

        return code.toString();
    }

    @Override
    public String toPrint(String indent) {
        return indent + "BlockNode\n" +
                decs.stream().map(d -> d.toPrint(indent + "  ")).reduce("", String::concat) +
                stms.stream().map(s -> s.toPrint(indent + "  ")).reduce("", String::concat);
    }
}
