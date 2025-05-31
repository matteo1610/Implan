package ast.dec;

import ast.Node;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTable;

import java.util.List;

public abstract class DecNode implements Node {

    public abstract List<SemanticError> checkSemantics(semanticAnalysis.SymbolTable ST, int nesting, int offset);
}
