package semanticAnalysis;

import ast.type.Type;

import java.util.*;

public class SymbolTable {
    private final Deque<Map<String, SymbolTableEntry>> environments;

    public SymbolTable() {
        environments = new ArrayDeque<>();
    }

    public void enterScope() {
        environments.push(new HashMap<>());
    }

    public void exitScope() {
        environments.pop();
    }

    public boolean addVariable(String id, Type type, int offset, int nesting) {
        return addFunction(id, type, offset, nesting, null);
    }

    public boolean addFunction(String id, Type type, int offset, int nesting, String label) {
        Map<String, SymbolTableEntry> currentScope = environments.peek();
        if (currentScope == null || currentScope.containsKey(id)) {
            return false; // No scope or function already declared in this scope
        }
        currentScope.put(id, new SymbolTableEntry(id, type, offset, nesting, label));
        return true;
    }

    public SymbolTableEntry lookup(String id) {
        for (Map<String, SymbolTableEntry> scope : environments) {
            if (scope.containsKey(id)) {
                return scope.get(id);
            }
        }
        return null;
    }

    public SymbolTableEntry lookupTop(String id) {
        if (!environments.isEmpty()) {
            Map<String, SymbolTableEntry> topScope = environments.peek();
            return topScope.get(id);
        }
        return null; // No scopes available
    }
}
