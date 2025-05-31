package ast.exp;

import ast.type.FunctionType;
import ast.type.Type;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTableEntry;
import semanticAnalysis.SymbolTable;

import java.util.ArrayList;
import java.util.List;

public class FunCallExpNode extends ExpNode {
    private final String id;
    private final List<ExpNode> args;
    private FunctionType type;

    public FunCallExpNode(String id, List<ExpNode> args) {
        this.id = id;
        this.args = args;
    }

    @Override
    public Type typeCheck() {
        return type.getReturnType();
    }

    @Override
    public List<SemanticError> checkSemantics(SymbolTable st, int nesting) {
        SymbolTableEntry entry = st.lookup(id);
        if (entry != null && entry.type() instanceof FunctionType) {
            if (args.size() != ((FunctionType) entry.type()).getParamTypes().size()) {
                return List.of(new SemanticError("Function " + id + " called with wrong number of arguments"));
            }
            List<SemanticError> errors = new ArrayList<>();
            for (ExpNode arg : args) {
                errors.addAll(arg.checkSemantics(st, nesting));
            }
            type = (FunctionType) (entry.type());
            return errors;
        }
        return List.of(new SemanticError("Function " + id + " not declared"));
    }

    @Override
    public String codeGeneration() {
        return "";
    }

    @Override
    public String toPrint(String indent) {
        return indent + "FunCallExpNode " + id + "\n" +
                args.stream().map(a -> a.toPrint(indent + "  ")).reduce("", String::concat);
    }
}
