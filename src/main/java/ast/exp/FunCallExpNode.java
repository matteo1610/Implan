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
    private int declarationNesting;
    private int currentNesting;
    private String label;

    public FunCallExpNode(String id, List<ExpNode> args) {
        this.id = id;
        this.args = args;
    }

    @Override
    public List<SemanticError> checkSemantics(SymbolTable symbolTable, int nesting) {
        SymbolTableEntry entry = symbolTable.lookup(id);
        if (entry == null || !(entry.type() instanceof FunctionType funType)) {
            return List.of(new SemanticError("Function '" + id + "' not declared"));
        }

        if (args.size() != funType.getParamTypes().size()) {
            return List.of(new SemanticError("Function '" + id + "' called with wrong number of arguments"));
        }

        List<SemanticError> errors = new ArrayList<>();
        for (ExpNode arg : args) {
            errors.addAll(arg.checkSemantics(symbolTable, nesting));
        }

        this.type = funType;
        this.declarationNesting = entry.nestingLevel();
        this.currentNesting = nesting;
        this.label = entry.label();
        return errors;
    }

    @Override
    public Type typeCheck() {
        return type.getReturnType();
    }

    @Override
    public String codeGeneration() {
        StringBuilder code = new StringBuilder();

        String dereference = "store T1 0(T1)\n".repeat(Math.max(0, currentNesting - declarationNesting));

        code.append("pushr FP\n")                          // save caller's FP
                .append("move AL T1\n")                    // T1 = current static link
                .append(dereference)                       // follow chain if needed
                .append("pushr T1\n");                     // push correct static link

        for (ExpNode arg : args) { // push arguments
            code.append(arg.codeGeneration()).append("pushr A0\n");
        }

        code.append("move SP FP\n")
                .append("addi FP ").append(args.size() + 2).append("\n") // +2 for AL and RA
                .append("move FP AL\n")
                .append("subi AL 1\n")
                .append("jsub ").append(label).append("\n");

        return code.toString();
    }

    @Override
    public String toPrint(String indent) {
        return indent + "FunCallExpNode " + id + "\n" +
                args.stream().map(a -> a.toPrint(indent + "  ")).reduce("", String::concat);
    }
}
