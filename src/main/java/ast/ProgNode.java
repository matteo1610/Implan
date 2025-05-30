package ast;

import ast.dec.DecNode;
import ast.dec.VarDecNode;
import ast.stm.StmNode;
import ast.type.ErrorType;
import ast.type.Type;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTable;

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
    public Type typeCheck(SymbolTable symbolTable) {
        symbolTable.enterScope();

        if (!typeCheckDeclarations(symbolTable) || !typeCheckStatements(symbolTable)) {
            symbolTable.exitScope();
            return new ErrorType("Error in declarations or statements");
        }

        Type resultType = retExp.typeCheck(symbolTable);
        symbolTable.exitScope();
        return resultType;
    }

    private boolean typeCheckDeclarations(SymbolTable table) {
        int offset = -1;
        for (DecNode dec : decs) {
            if (dec instanceof VarDecNode varDec) {
                varDec.setOffset(offset--);
            }
            if (dec.typeCheck(table) instanceof ErrorType) {
                return false; // Type mismatch or variable already declared
            }
        }
        return true;
    }

    private boolean typeCheckStatements(SymbolTable table) {
        for (StmNode stm : stms) {
            if (stm.typeCheck(table) instanceof ErrorType) {
                return false; // Error in statement type checking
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
        String code = "";
        //codegen dec
        //codegen stm
        //codegen exp
        code += retExp.codeGeneration();
        code += "halt\n";
        return code;
    }

    @Override
    public String toPrint(String indent) {
        return indent + "Prog\n" +
                decs.stream().map(d -> d.toPrint(indent + "  ")).reduce("", String::concat) +
                stms.stream().map(s -> s.toPrint(indent + "  ")).reduce("", String::concat) +
                retExp.toPrint(indent + "  ");
    }
}
