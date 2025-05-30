package ast.stm;

import ast.exp.ExpNode;
import ast.type.ErrorType;
import ast.type.FunctionType;
import ast.type.Type;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTableEntry;
import semanticAnalysis.SymbolTable;

import java.util.List;

public class FunCallNode extends StmNode {
    private final String id;
    private final List<ExpNode> args;

    public FunCallNode(String id, List<ExpNode> args) {
        this.id = id;
        this.args = args;
    }

    @Override
    public Type typeCheck(SymbolTable symbolTable) {
        SymbolTableEntry entry = symbolTable.lookup(id);
        if (entry == null || !entry.isFunction()) {
            return new ErrorType(); // Function isn't found or is a variable
        }

        FunctionType funType = (FunctionType) entry.type();
        if (!argumentMatch(funType, symbolTable)) {
            return new ErrorType(); // Argument types don't match
        }
        return funType.getReturnType();
    }

    private boolean argumentMatch(FunctionType funType, SymbolTable symbolTable) {
        List<Type> expected = funType.getParamTypes();
        if (expected.size() != args.size()) {
            return false; // Number of arguments doesn't match
        }

        for (int i = 0; i < args.size(); i++) {
            Type argType = args.get(i).typeCheck(symbolTable);
            if (!argType.equals(expected.get(i))) {
                return false; // Type mismatch
            }
        }
        return true;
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
        return indent + "FunCallStmNode " + id + "\n" +
                args.stream().map(a -> a.toPrint(indent + "  ")).reduce("", String::concat);
    }
}
