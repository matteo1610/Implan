package ast.exp;

import ast.type.IntType;
import ast.type.Type;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTable;

import java.util.List;

public class IntNode extends ExpNode {
    private final int value;

    public IntNode(int value) {
        this.value = value;
    }

    @Override
    public Type typeCheck() {
        return new IntType();
    }

    @Override
    public List<SemanticError> checkSemantics(SymbolTable symbolTable, int nesting) {
        return List.of();
    }

    @Override
    public String codeGeneration() {
        return "storei A0 " + value + "\n";
    }

    @Override
    public String toPrint(String indent) {
        return indent + "IntNode " + value + "\n";
    }
}
