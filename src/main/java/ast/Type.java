package ast;

public class Type extends Node {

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
