package ast.stm;

import ast.exp.ExpNode;
import ast.type.ErrorType;
import ast.type.Type;
import ast.type.VoidType;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTableEntry;
import semanticAnalysis.SymbolTable;

import java.util.List;

public class AssignNode extends StmNode {
    private final String id;
    private final ExpNode exp;

    public AssignNode(String id, ExpNode exp) {
        this.id = id;
        this.exp = exp;
    }

    @Override
    public Type typeCheck(SymbolTable symbolTable) {
        SymbolTableEntry entry = symbolTable.lookup(id);
        if (entry == null || entry.isFunction()) {
            return new ErrorType(); // Variable isn't found or is a function
        }

        Type expType = exp.typeCheck(symbolTable);
        if (!entry.type().equals(expType)) {
            return new ErrorType(); // Type mismatch
        }
        return new VoidType();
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
        return indent + "Assign: " + id + "\n" +
                exp.toPrint(indent + "  ");
    }
}
