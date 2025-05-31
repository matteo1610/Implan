package ast.exp;

import ast.type.Type;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTable;
import semanticAnalysis.SymbolTableEntry;

import java.util.List;

public class IdNode extends ExpNode {
    private final String id;
    private Type type;

    public IdNode(String id) {
        this.id = id;
    }

    @Override
    public Type typeCheck() {
        return type;
    }

    @Override
    public List<SemanticError> checkSemantics(SymbolTable st, int nesting) {
        SymbolTableEntry entry = st.lookup(id);
        if (entry == null) {
            return List.of(new SemanticError("Identifier " + id + " not declared"));
        }
        type = entry.type();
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
