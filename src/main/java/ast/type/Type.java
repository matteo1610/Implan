package ast.type;

import ast.Node;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTable;

import java.util.List;

public abstract class Type implements Node {

    @Override
    public boolean equals(Object obj) {
        return this.getClass().equals(obj.getClass());
    }

    @Override
    public Type typeCheck(SymbolTable symbolTable) {
        throw new UnsupportedOperationException("typeCheck() unsupported for Type");
    }

    @Override
    public String codeGeneration() {
        throw new UnsupportedOperationException("codeGeneration() unsupported for Type");
    }

    @Override
    public List<SemanticError> checkSemantics(SymbolTable st) {
        throw new UnsupportedOperationException("checkSemantics() unsupported for Type");
    }

    @Override
    public String toPrint(String indent) {
        return indent + this.getClass().getSimpleName() + "\n";
    }
}
