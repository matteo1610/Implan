package ast.exp;

import ast.type.Type;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTable;
import semanticAnalysis.SymbolTableEntry;

import java.util.List;

public class IdNode extends ExpNode {
    private final String id;
    private Type type;
    private int offset;
    private int declarationNesting;
    private int currentNesting;

    public IdNode(String id) {
        this.id = id;
    }

    @Override
    public List<SemanticError> checkSemantics(SymbolTable symbolTable, int nesting) {
        SymbolTableEntry entry = symbolTable.lookup(id);
        if (entry == null) {
            return List.of(new SemanticError("Identifier '" + id + "' not declared"));
        }

        type = entry.type();
        offset = entry.offset();
        declarationNesting = entry.nestingLevel();
        currentNesting = nesting;

        return List.of();
    }

    @Override
    public Type typeCheck() {
        return type;
    }

    @Override
    public String codeGeneration() {
        return "move AL T1\n" +
                "store T1 0(T1)\n".repeat(Math.max(0, currentNesting - declarationNesting)) +
                "store A0 -" + offset + "(T1)\n";
    }

    @Override
    public String toPrint(String indent) {
        return indent + "IdNode " + id + "\n";
    }
}
