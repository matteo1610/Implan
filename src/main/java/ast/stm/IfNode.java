package ast.stm;

import ast.exp.ExpNode;
import ast.type.BoolType;
import ast.type.ErrorType;
import ast.type.Type;
import ast.type.VoidType;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTable;
import vm.SimpLanlib;

import java.util.ArrayList;
import java.util.List;

public class IfNode extends StmNode {
    private final ExpNode condition;
    private final StmNode thenBranch;
    private final StmNode elseBranch;

    public IfNode(ExpNode condition, StmNode thenBranch, StmNode elseBranch) {
        this.condition = condition;
        this.thenBranch = thenBranch;
        this.elseBranch = elseBranch;
    }

    public IfNode(ExpNode condition, StmNode thenBranch) {
        this(condition, thenBranch, null);
    }

    @Override
    public List<SemanticError> checkSemantics(SymbolTable symbolTable, int nesting) {
        List<SemanticError> errors = new ArrayList<>(condition.checkSemantics(symbolTable, nesting));
        errors.addAll(thenBranch.checkSemantics(symbolTable, nesting));
        if (elseBranch != null) {
            errors.addAll(elseBranch.checkSemantics(symbolTable, nesting));
        }
        return errors;
    }

    @Override
    public Type typeCheck() {
        Type conditionType = condition.typeCheck();
        if (!(conditionType instanceof BoolType)) {
            return new ErrorType("Type error: condition in if-statement must be boolean, found: " + conditionType);
        }

        Type thenType = thenBranch.typeCheck();
        if (thenType instanceof ErrorType) {
            return thenType;
        }

        if (elseBranch != null) {
            Type elseType = elseBranch.typeCheck();
            if (elseType instanceof ErrorType) {
                return elseType;
            }
        }

        return new VoidType();
    }

    @Override
    public String codeGeneration() {
        String falseBranch = SimpLanlib.freshLabel();
        String endBranch = SimpLanlib.freshLabel();

        StringBuilder code = new StringBuilder();
        code.append("// if condition\n")
                .append(condition.codeGeneration())
                .append("storei T1 0\n")
                .append("beq A0 T1 ").append(falseBranch).append("\n")
                .append("// then branch\n")
                .append(thenBranch.codeGeneration())
                .append("b ").append(endBranch).append("\n")
                .append(falseBranch).append(":\n");

        if (elseBranch != null) {
            code.append("// else branch\n")
                    .append(elseBranch.codeGeneration());
        }

        code.append(endBranch).append(":\n");

        return code.toString();
    }

    @Override
    public String toPrint(String indent) {
        return indent + "IfNode\n" +
                indent + "  Condition:\n" + condition.toPrint(indent + "    ") +
                indent + "  Then:\n" + thenBranch.toPrint(indent + "    ") +
                (elseBranch != null ? indent + "  Else:\n" + elseBranch.toPrint(indent + "    ") : "");
    }
}
