package ast.exp;

import ast.type.BoolType;
import ast.type.ErrorType;
import ast.type.IntType;
import ast.type.Type;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTable;
import vm.SimpLanlib;

import java.util.List;

public class UnaryOpNode extends ExpNode {
    private final String operator;
    private final ExpNode exp;

    public UnaryOpNode(String operator, ExpNode exp) {
        this.operator = operator;
        this.exp = exp;
    }

    @Override
    public List<SemanticError> checkSemantics(SymbolTable symbolTable, int nesting) {
        return exp.checkSemantics(symbolTable, nesting);
    }

    @Override
    public Type typeCheck() {
        Type expType = exp.typeCheck();

        return switch (operator) {
            case "!" -> {
                if (expType instanceof BoolType) {
                    yield new BoolType();
                }
                yield new ErrorType("Type error: '!' operator requires a boolean expression, found: " + expType);
            }
            case "-", "+" -> {
                if (expType instanceof IntType) {
                    yield new IntType();
                }
                yield new ErrorType("Type error: unary operator '" + operator + "' requires an integer expression, " +
                        "found: " + expType);
            }
            default -> new ErrorType("Type error: unknown unary operator '" + operator + "'");
        };
    }

    @Override
    public String codeGeneration() {
        switch (operator) {
            case "!": {
                String trueBranch = SimpLanlib.freshLabel();
                String endBranch = SimpLanlib.freshLabel();
                return exp.codeGeneration() +
                        "storei T1 1\n" +
                        "beq A0 T1 " + trueBranch + "\n" +
                        "storei A0 1\n" +
                        "b " + endBranch + "\n" +
                        trueBranch + ":\n" +
                        "storei A0 0\n" +
                        endBranch + ":\n";
            }
            case "-":
                return exp.codeGeneration() +
                        "storei T1 0\n" +
                        "sub T1 A0\n" +
                        "popr A0\n";
            case "+":
                return exp.codeGeneration();
            default:
                return "// Error: unknown unary operator '" + operator + "'\n";
        }
    }

    @Override
    public String toPrint(String indent) {
        return indent + "UnaryOpNode '" + operator + "'\n" +
                exp.toPrint(indent + "  ");
    }
}
