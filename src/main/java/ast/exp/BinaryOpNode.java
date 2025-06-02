package ast.exp;

import ast.type.BoolType;
import ast.type.ErrorType;
import ast.type.IntType;
import ast.type.Type;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTable;
import vm.SimpLanlib;

import java.util.ArrayList;
import java.util.List;

public class BinaryOpNode extends ExpNode {
    private final String operator;
    private final ExpNode left;
    private final ExpNode right;

    public BinaryOpNode(String operator, ExpNode left, ExpNode right) {
        this.operator = operator;
        this.left = left;
        this.right = right;
    }

    @Override
    public List<SemanticError> checkSemantics(SymbolTable symbolTable, int nesting) {
        List<SemanticError> errors = new ArrayList<>(left.checkSemantics(symbolTable, nesting));
        errors.addAll(right.checkSemantics(symbolTable, nesting));
        return errors;
    }

    @Override
    public Type typeCheck() {
        Type leftType = left.typeCheck();
        Type rightType = right.typeCheck();

        if (!leftType.equals(rightType)) {
            return new ErrorType("Type mismatch in binary operation '" + operator + "': left is " + leftType + ", " +
                    "right is " + rightType);
        }

        return switch (operator) {
            case "+", "-", "*", "/" -> {
                if (leftType instanceof IntType) yield new IntType();
                yield new ErrorType("Arithmetic operator '" + operator + "' requires integer operands");
            }
            case "<", "<=", ">", ">=" -> {
                if (leftType instanceof IntType) yield new BoolType();
                yield new ErrorType("Comparison operator '" + operator + "' requires integer operands");
            }
            case "==", "!=" -> {
                if (leftType instanceof IntType || leftType instanceof BoolType) yield new BoolType();
                yield new ErrorType("Equality operator '" + operator + "' requires integer or boolean operands");
            }
            case "&&", "||" -> {
                if (leftType instanceof BoolType) yield new BoolType();
                yield new ErrorType("Logical operator '" + operator + "' requires boolean operands");
            }
            default -> new ErrorType("Unknown operator: '" + operator + "'");
        };
    }

    @Override
    public String codeGeneration() {
        return left.codeGeneration() +
                "pushr A0\n" +
                right.codeGeneration() +
                "popr T1\n" +
                switch (operator) {
                    case "+", "-", "*", "/" -> codeGenArithmetic();
                    case "<", "<=", ">", ">=", "==", "!=" -> codeGenComparison();
                    case "&&", "||" -> codeGenLogical();
                    default -> "// Error: unknown operator '" + operator + "'\n";
                };
    }

    private String codeGenArithmetic() {
        return switch (operator) {
            case "+" -> "add T1 A0\npopr A0\n";
            case "-" -> "sub T1 A0\npopr A0\n";
            case "*" -> "mul T1 A0\npopr A0\n";
            case "/" -> "div T1 A0\npopr A0\n";
            default -> "// Unknown arithmetic operator\n";
        };
    }


    private String codeGenComparison() {
        String trueBranch = SimpLanlib.freshLabel();
        String endBranch = SimpLanlib.freshLabel();
        StringBuilder code = new StringBuilder();

        switch (operator) {
            case "<"  -> code.append("addi T1 1\nbleq T1 A0 ").append(trueBranch).append("\n");
            case "<=" -> code.append("bleq T1 A0 ").append(trueBranch).append("\n");
            case ">"  -> code.append("addi A0 1\nbleq A0 T1 ").append(trueBranch).append("\n");
            case ">=" -> code.append("bleq A0 T1 ").append(trueBranch).append("\n");
            case "==", "!=" -> code.append("beq A0 T1 ").append(trueBranch).append("\n");
            default -> code.append("// Unknown comparison operator\n");
        }

        if (operator.equals("!=")) {
            code.append("storei A0 1\n")
                    .append("b ").append(endBranch).append("\n")
                    .append(trueBranch).append(":\n")
                    .append("storei A0 0\n");
        } else {
            code.append("storei A0 0\n")
                    .append("b ").append(endBranch).append("\n")
                    .append(trueBranch).append(":\n")
                    .append("storei A0 1\n");
        }

        code.append(endBranch).append(":\n");
        return code.toString();
    }


    private String codeGenLogical() {
        String trueBranch = SimpLanlib.freshLabel();
        String endBranch = SimpLanlib.freshLabel();
        StringBuilder code = new StringBuilder();

        if (operator.equals("&&")) {
            code.append("mul A0 T1\n")
                    .append("popr A0\n")
                    .append("storei T1 1\n")
                    .append("bleq T1 A0 ").append(trueBranch).append("\n");
        } else if (operator.equals("||")) {
            code.append("add A0 T1\n")
                    .append("popr A0\n")
                    .append("storei T1 1\n")
                    .append("bleq T1 A0 ").append(trueBranch).append("\n");
        } else {
            code.append("// Unknown logical operator\n");
        }

        code.append("storei A0 0\n")
                .append("b ").append(endBranch).append("\n")
                .append(trueBranch).append(":\n")
                .append("storei A0 1\n")
                .append(endBranch).append(":\n");

        return code.toString();
    }

    @Override
    public String toPrint(String indent) {
        return indent + "BinaryOpNode '" + operator + "'\n" +
                left.toPrint(indent + "  ") + right.toPrint(indent + "  ");
    }
}
