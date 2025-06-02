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

public class WhileNode extends StmNode {
    private final ExpNode condition;
    private final StmNode body;

    public WhileNode(ExpNode condition, StmNode body) {
        this.condition = condition;
        this.body = body;
    }

    @Override
    public List<SemanticError> checkSemantics(SymbolTable symbolTable, int nesting) {
        List<SemanticError> errors = new ArrayList<>(condition.checkSemantics(symbolTable, nesting));
        errors.addAll(body.checkSemantics(symbolTable, nesting));
        return errors;
    }

    @Override
    public Type typeCheck() {
        Type condType = condition.typeCheck();
        if (!(condType instanceof BoolType)) {
            return new ErrorType("Type error: condition of 'while' must be boolean, found: " + condType);
        }

        Type bodyType = body.typeCheck();
        if (bodyType instanceof ErrorType) {
            return bodyType;
        }

        return new VoidType();
    }

    @Override
    public String codeGeneration() {
        String whileLabel = SimpLanlib.freshLabel();
        String endLabel = SimpLanlib.freshLabel();

        return whileLabel + ":\n" +
                condition.codeGeneration() +
                "storei T1 0\n" +
                "beq A0 T1 " + endLabel + "\n" +
                body.codeGeneration() +
                "b " + whileLabel + "\n" +
                endLabel + ":\n";
    }

    @Override
    public String toPrint(String indent) {
        return indent + "WhileNode\n" +
                indent + "  Condition:\n" + condition.toPrint(indent + "    ") +
                indent + "  Body:\n" + body.toPrint(indent + "    ");
    }
}
