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
    private int declarationNesting;
    private int currentNesting;
    private String label;

    public FunCallNode(String id, List<ExpNode> args) {
        this.id = id;
        this.args = args;
    }

    @Override
    public List<SemanticError> checkSemantics(SymbolTable symbolTable, int nesting) {
        SymbolTableEntry entry = symbolTable.lookup(id);
        if (entry == null || !entry.isFunction()) {
            return List.of(new SemanticError("Function '" + id + "' not declared or is not a function"));
        }
        FunctionType funType = (FunctionType) entry.type();
        if (args.size() != funType.getParamTypes().size()) {
            return List.of(new SemanticError("Function '" + id + "' called with " + args.size() + " arguments, but " +
                    "expected " + funType.getParamTypes().size()));
        }
        List<SemanticError> errors = new ArrayList<>();
        for (ExpNode arg : args) {
            errors.addAll(arg.checkSemantics(symbolTable, nesting));
        }

        type = funType;
        declarationNesting = entry.nestingLevel();
        currentNesting = nesting;
        label = entry.label();

        return errors;
    }

    @Override
    public Type typeCheck() {
        List<Type> expectedTypes = type.getParamTypes();

        for (int i = 0; i < args.size(); i++) {
            Type actualType = args.get(i).typeCheck();
            Type expectedType = expectedTypes.get(i);
            if (!actualType.equals(expectedType)) {
                return new ErrorType("Type mismatch in argument " + (i + 1) + " of function call '" + id + "': " +
                        "expected " + expectedType + ", found " + actualType);
            }
        }

        return new VoidType();
    }

    @Override
    public String codeGeneration() {
        // generate static link dereferencing chain
        String deference = "store T1 0(T1)\n".repeat(Math.max(0, currentNesting - declarationNesting));
        // generate code for evaluating and pushing each argument
        StringBuilder argsGen = new StringBuilder();
        for (ExpNode exp : args) {
            argsGen.append(exp.codeGeneration()).append("pushr A0\n");
        }

        return "pushr FP\n" +                       // save caller's frame pointer
                "move AL T1\n" +                    // copy current access link to T1
                deference +                         // follow static links to the callee's frame
                "pushr T1\n" +                      // push the static link for the callee
                argsGen +                           // push arguments (already evaluated)
                "move SP FP\n" +                    // set FP to point to new stack frame
                "addi FP " + (args.size() + 2) + "\n" + // FP += args + AL + RA
                "move FP AL\n" +                    // set AL to current frame pointer
                "subi AL 1\n" +                     // adjust AL as required by VM
                "jsub " + label + "\n"              // Jump to function label
                ;
    }

    @Override
    public String toPrint(String indent) {
        return indent + "FunCallStmNode " + id + "\n" +
                args.stream().map(a -> a.toPrint(indent + "  ")).reduce("", String::concat);
    }
}
