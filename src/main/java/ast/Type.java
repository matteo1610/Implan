package ast;

public class Type extends Node {

    @Override
    public Type typeCheck() {
        return this;
    }

    @Override
    public String codeGeneration() {
        return new UnsupportedOperationException("codeGeneration() not implemented yet").toString();
    }

//    @Override
//    public ArrayList<SemanticError> checkSemantics(SymbolTable ST, int _nesting) {
//        return new ArrayList<SemanticError>();
//    }

    @Override
    public String toPrint(String indent) {
        return indent + this.getClass().getSimpleName() + "\n";
    }


}
