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
    private int nesting;
    private int currentNesting;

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
        offset = entry.offset();
        this.nesting = entry.nestingLevel();
        currentNesting = nesting;
        return List.of();
    }

    @Override
    public String codeGeneration() {
        String code = "move AL T1\n";

        for(int i=0; i<currentNesting-nesting; i++){
            code += "store T1 0(T1)\n";
        }
        System.out.println("offset di x "+offset);
        return code + "store A0 -"+offset+"(T1)\n";
    }

    @Override
    public String toPrint(String indent) {
        return indent + "IdNode " + id + "\n";
    }
}
