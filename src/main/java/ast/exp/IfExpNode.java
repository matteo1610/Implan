package ast.exp;

import ast.Node;
import ast.type.BoolType;
import ast.type.ErrorType;
import ast.type.Type;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTable;
import vm.SimpLanlib;

import java.util.ArrayList;
import java.util.List;

public class IfExpNode extends ExpNode {
    private final ExpNode guard;
    private final Node thenBranch;
    private final Node elseBranch;

    public IfExpNode(ExpNode guard, Node thenBranch, Node elseBranch) {
        this.guard = guard;
        this.thenBranch = thenBranch;
        this.elseBranch = elseBranch;
    }

    @Override
    public List<SemanticError> checkSemantics(SymbolTable symbolTable, int nesting) {
        List<SemanticError> errors = new ArrayList<>(guard.checkSemantics(symbolTable, nesting));
        errors.addAll(thenBranch.checkSemantics(symbolTable, nesting));
        errors.addAll(elseBranch.checkSemantics(symbolTable, nesting));
        return errors;
    }

    @Override
    public Type typeCheck() {
        Type guardType = guard.typeCheck();
        if (!(guardType instanceof BoolType)) {
            return new ErrorType("Type error: the guard of an if-expression must be boolean, found " + guardType);
        }

        Type thenType = thenBranch.typeCheck();
        Type elseType = elseBranch.typeCheck();
        if (!thenType.equals(elseType)) {
            return new ErrorType("Type error: then and else branches must have the same type. Found: " +
                    thenType + " and " + elseType);
        }
        return thenType;
    }

    @Override
    public String codeGeneration() {
        String falseBranch = SimpLanlib.freshLabel();
        String endBranch = SimpLanlib.freshLabel();

        return guard.codeGeneration() +
                "storei T1 0\n" +
                "beq A0 T1 " + falseBranch + "\n" +
                "// true branch\n" +
                thenBranch.codeGeneration() +
                "b " + endBranch + "\n" +
                falseBranch + ":\n" +
                "// false branch\n" +
                elseBranch.codeGeneration() +
                endBranch + ":\n";
    }

    @Override
    public String toPrint(String indent) {
        return indent + "IfExpNode\n" +
                guard.toPrint(indent + "  ") +
                indent + "  Then:\n" + thenBranch.toPrint(indent + "    ") +
                indent + "  Else:\n" + elseBranch.toPrint(indent + "    ");
    }
}
