package ast.exp;

import ast.type.BoolType;
import ast.type.ErrorType;
import ast.type.IntType;
import ast.type.Type;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTable;

import java.util.List;

public class UnaryOpNode extends ExpNode {
    private final String operator;
    private final ExpNode exp;

    public UnaryOpNode(String operator, ExpNode exp) {
        this.operator = operator;
        this.exp = exp;
    }

    @Override
    public Type typeCheck(SymbolTable symbolTable) {
        Type expType = exp.typeCheck(symbolTable);

        return switch (operator) {
            case "!" -> (expType instanceof BoolType) ? new BoolType() : new ErrorType("Type Error: Expected boolean type for '!' operator");
            case "-", "+" -> (expType instanceof IntType) ? new IntType() : new ErrorType("Type Error: Expected integer type for unary operator '" + operator + "'");
            default -> new ErrorType("Type Error: Unknown unary operator '" + operator + "'");
        };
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
        return indent + "UnaryOpNode '" + operator + "'\n" +
                exp.toPrint(indent + "  ");
    }
}
