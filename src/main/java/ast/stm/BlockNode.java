package ast.stm;

import ast.dec.DecNode;
import ast.dec.VarDecNode;
import ast.exp.ExpNode;
import ast.type.ErrorType;
import ast.type.Type;
import ast.type.VoidType;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTable;

import java.util.List;

public class BlockNode extends StmNode {
    private final List<DecNode> decs;
    private final List<StmNode> stms;
    private final ExpNode retExp; // used for then and else branches in IfExpNode

    public BlockNode(List<DecNode> decs, List<StmNode> stms) {
        this(decs, stms, null);
    }

    public BlockNode(List<DecNode> decs, List<StmNode> stms, ExpNode retExp) {
        this.decs = decs;
        this.stms = stms;
        this.retExp = retExp;
    }

    @Override
    public Type typeCheck(SymbolTable symbolTable) {
        symbolTable.enterScope();

        if (!typeCheckDeclarations(symbolTable) || !typeCheckStatements(symbolTable)) {
            symbolTable.exitScope();
            return new ErrorType("");
        }

        Type result = (retExp != null) ? retExp.typeCheck(symbolTable) : new VoidType();
        symbolTable.exitScope();
        return result;
    }

    private boolean typeCheckDeclarations(SymbolTable symbolTable) {
        int offset = -1;
        for (DecNode dec : decs) {
            if (dec instanceof VarDecNode varDec) {
                varDec.setOffset(offset--);
            }
            if (dec.typeCheck(symbolTable) instanceof ErrorType) {
                return false;
            }
        }
        return true;
    }

    private boolean typeCheckStatements(SymbolTable symbolTable) {
        for (StmNode stm : stms) {
            if (stm.typeCheck(symbolTable) instanceof ErrorType) {
                return false;
            }
        }
        return true;
    }

    @Override
    public List<SemanticError> checkSemantics(SymbolTable st) {
        return List.of();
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
