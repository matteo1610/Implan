package ast;

import ast.type.Type;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTable;

import java.util.List;

public interface Node {

    Type typeCheck();

    List<SemanticError> checkSemantics(SymbolTable st, int nesting);

    String codeGeneration();

    String toPrint(String indent);
}
