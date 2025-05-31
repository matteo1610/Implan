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
    private int nesting;
    private int currentNesting;
    private String label;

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
        this.nesting = entry.nestingLevel();
        currentNesting = nesting;
        label = entry.label();
        return errors;
    }

    @Override
    public String codeGeneration() {
        String deference = "";
        for (int i=0; i<currentNesting-nesting; i++){
            deference += "store T1 0(T1)\n";
        }

        String argsGen ="";
        for(ExpNode exp : args){
            argsGen +=   exp.codeGeneration()+
                    "pushr A0\n";
        }

        String code =   "pushr FP\n" +
                "move AL T1\n"+
                deference+
                "pushr T1\n" +
                argsGen+
                "move SP FP\n"+
                "addi FP "+(args.size()+2)+"\n"+
                "move FP AL\n"+
                "subi AL 1\n"+
                "jsub "+label+"\n"
                ;
        return code;
    }

    @Override
    public String toPrint(String indent) {
        return indent + "FunCallStmNode " + id + "\n" +
                args.stream().map(a -> a.toPrint(indent + "  ")).reduce("", String::concat);
    }
}
