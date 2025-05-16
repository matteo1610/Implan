package ast.type;

import ast.Node;

public abstract class Type implements Node {
    // TODO: per gestire il type check potrebbe essere utile creare un metodo di confronti tra tipi isEqual
    @Override
    public Type typeCheck() {
        return this;
    }

    @Override
    public String codeGeneration() {
        throw new UnsupportedOperationException("codeGeneration() unsupported for Type");
    }

//    @Override
//    public ArrayList<SemanticError> checkSemantics(SymbolTable ST, int _nesting) {
//        throw new UnsupportedOperationException("checkSemantics() unsupported for Type");
//    }

    @Override
    public String toPrint(String indent) {
        return indent + this.getClass().getSimpleName() + "\n";
    }
}
