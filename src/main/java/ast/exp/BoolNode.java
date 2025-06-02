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
    public List<SemanticError> checkSemantics(SymbolTable symbolTable, int nesting) {
        return List.of();
    }

    @Override
    public Type typeCheck() {
        return new BoolType();
    }

    @Override
    public String codeGeneration() {
        return "storei A0 " + (value ? "1" : "0") + "\n";
    }

    @Override
    public String toPrint(String indent) {
        return indent + "BoolNode " + value + "\n";
    }
}
