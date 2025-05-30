package ast.exp;

import ast.type.BoolType;
import ast.type.Type;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTable;

import java.util.List;

public class BoolNode extends ExpNode {
    private final boolean value;

    public BoolNode(boolean value) {
        this.value = value;
    }

    @Override
    public Type typeCheck(SymbolTable symbolTable) {
        return new BoolType();
    }

    @Override
    public List<SemanticError> checkSemantics(SymbolTable st) {
        return List.of();
    }

    @Override
    public String codeGeneration() {
        if(value)
            return "storei A0 1\n";
        else
            return "storei A0 0\n";
    }

    @Override
    public String toPrint(String indent) {
        return indent + "BoolNode " + value + "\n";
    }
}
