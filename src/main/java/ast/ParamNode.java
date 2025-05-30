package ast;

import ast.type.Type;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTable;

import java.util.List;

public class ParamNode implements Node {
    private final String id;
    private final Type type;

    public ParamNode(String id, Type type) {
        this.id = id;
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public Type getType() {
        return type;
    }

    @Override
    public Type typeCheck(SymbolTable symbolTable) {
        return type;
    }

    @Override
    public List<SemanticError> checkSemantics(SymbolTable st) {
        return List.of();
    }

    @Override
    public String codeGeneration() {
        return "";
    }

    @Override
    public String toPrint(String indent) {
        return indent + "ParamNode " + id + ": " +
                type.toPrint( "  ");
    }
}
