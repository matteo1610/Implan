package ast;

import ast.type.Type;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTable;

import java.util.List;

/**
 * Represents a generic node in the Abstract Syntax Tree (AST). All nodes must implement semantic checking, type
 * checking, code generation, and pretty printing for visualization.
 */
public interface Node {
    /**
     * Performs type checking on the node and returns the inferred type.
     *
     * @return the resulting type of the expression, or ErrorType if a type error is found.
     */
    Type typeCheck();

    /**
     * Performs semantic analysis on the node.
     *
     * @param symbolTable the symbol table used to check identifiers and scopes
     * @param nesting the current nesting level in the program
     * @return a list of semantic errors found in the node (empty if none)
     */
    List<SemanticError> checkSemantics(SymbolTable symbolTable, int nesting);

    /**
     * Generates SVM-compatible assembly code for this node.
     *
     * @return a string representing the generated code
     */
    String codeGeneration();

    /**
     * Produces a human-readable string representation of this node, useful for debugging or printing the AST.
     *
     * @param indent indentation to apply for nested structures
     * @return a string representing the structure of this node
     */
    String toPrint(String indent);
}