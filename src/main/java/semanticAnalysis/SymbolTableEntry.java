package semanticAnalysis;

import ast.type.FunctionType;
import ast.type.Type;

public record SymbolTableEntry(String id, Type type, int offset, int nestingLevel, String label) {

    public boolean isFunction() {
        return type instanceof FunctionType;
    }
}
