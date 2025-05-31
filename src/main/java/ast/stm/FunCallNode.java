package ast.stm;

import ast.exp.ExpNode;
import ast.type.ErrorType;
import ast.type.FunctionType;
import ast.type.Type;
import ast.type.VoidType;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTable;
import semanticAnalysis.SymbolTableEntry;

import java.util.ArrayList;
import java.util.List;

public class FunCallNode extends StmNode {
    private final String id;
    private final List<ExpNode> args;
    private FunctionType type;

    public FunCallNode(String id, List<ExpNode> args) {
        this.id = id;
        this.args = args;
    }

    @Override
    public Type typeCheck() {
        for (int i = 0; i < args.size(); i++) {
            Type argType = args.get(i).typeCheck();
            if (!argType.equals(type.getParamTypes().get(i))) {
                return new ErrorType("Type mismatch in function call: expected " + type.getParamTypes().get(i)
                        + ", found " + argType + " for argument " + (i + 1));
            }
        }
        return new VoidType();
    }

    @Override
    public List<SemanticError> checkSemantics(SymbolTable st, int nesting) {
        SymbolTableEntry entry = st.lookup(id);
        if (entry == null || !entry.isFunction()) {
            return List.of(new SemanticError("Function " + id + " not declared or is not a function"));
        }
        if (args.size() != ((FunctionType) entry.type()).getParamTypes().size()) {
            return List.of(new SemanticError("Function " + id + " called with incorrect number of arguments"));
        }
        List<SemanticError> errors = new ArrayList<>();
        for (ExpNode arg : args) {
            errors.addAll(arg.checkSemantics(st, nesting));
        }
        type = (FunctionType) entry.type();
        return errors;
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
