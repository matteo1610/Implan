package ast;

//import semanticanalysis.SemanticError;
//import semanticanalysis.SymbolTable;

import ast.type.Type;

public interface Node {
    Type typeCheck();
    String codeGeneration();
//    public abstract List<SemanticError> checkSemantics(SymbolTable st);
    String toPrint(String indent);
}

