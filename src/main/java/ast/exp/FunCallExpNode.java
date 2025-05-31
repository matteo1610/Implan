package ast.exp;

import ast.type.FunctionType;
import ast.type.Type;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTableEntry;
import semanticAnalysis.SymbolTable;
import vm.SimpLanlib;

import java.util.ArrayList;
import java.util.List;

public class FunCallExpNode extends ExpNode {
    private final String id;
    private final List<ExpNode> args;
    private FunctionType type;
    private int nesting;
    private int currentNesting;
    private String label;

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
            this.nesting = entry.nestingLevel();
            currentNesting = nesting;
            label = entry.label();
            System.out.println("label della funzione "+id+ "= "+label);
            return errors;
        }
        return List.of(new SemanticError("Function " + id + " not declared"));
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
        return indent + "FunCallExpNode " + id + "\n" +
                args.stream().map(a -> a.toPrint(indent + "  ")).reduce("", String::concat);
    }
}
