package ast.exp;

import ast.type.ErrorType;
import ast.type.Type;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTableEntry;
import semanticAnalysis.SymbolTable;

import java.util.List;

public class IdNode extends ExpNode {
    private final String id;

    public IdNode(String id) {
        this.id = id;
    }

    @Override
    public Type typeCheck(SymbolTable symbolTable) {
        SymbolTableEntry entry = symbolTable.lookup(id);
        if (entry == null || entry.isFunction()) {
            return new ErrorType(); // Variable isn't found or is a function
        }
        return entry.type();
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
        return indent + "IdNode " + id + "\n";
    }
}
