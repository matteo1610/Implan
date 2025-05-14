package ast;

//import semanticanalysis.SemanticError;
//import semanticanalysis.SymbolTable;

import java.util.List;

public abstract class Node {
    public abstract Type typeCheck();
    public abstract String codeGeneration();
//    public abstract List<SemanticError> checkSemantics(SymbolTable st);
    public abstract String toPrint(String indent);
}

