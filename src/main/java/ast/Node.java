package ast;

import ast.type.Type;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTable;

import java.util.List;

public interface Node {

    Type typeCheck(SymbolTable symbolTable);

    List<SemanticError> checkSemantics(SymbolTable st);

    String codeGeneration();

    String toPrint(String indent);
}
