package ast.dec;

import ast.Node;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTable;

import java.util.List;

public abstract class DecNode implements Node {

    /**
     * Declarations require an offset to be checked semantically.
     * This method is unused and overridden by the more specific one.
     */
    @Override
    public List<SemanticError> checkSemantics(SymbolTable symbolTable, int nesting) {
        throw new UnsupportedOperationException("checkSemantics() unsupported for Declaration");
    }

    /**
     * Performs semantic checking for declarations, taking into account their offset in the stack.
     *
     * @param symbolTable the symbol table
     * @param nesting the nesting level
     * @param offset the memory offset of the declared variable or function
     * @return a list of semantic errors (empty if none)
     */
    public abstract List<SemanticError> checkSemantics(SymbolTable symbolTable, int nesting, int offset);
}
