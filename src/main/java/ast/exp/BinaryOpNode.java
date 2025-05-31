package ast.exp;

import ast.type.BoolType;
import ast.type.ErrorType;
import ast.type.IntType;
import ast.type.Type;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTable;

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
    public Type typeCheck() {
        Type leftType = left.typeCheck();
        Type rightType = right.typeCheck();

        if (!leftType.equals(rightType)) {
            return new ErrorType("Type mismatch in binary operation");
        }

        return switch (operator) {
            case "+", "-", "*", "/" -> (leftType instanceof IntType)
                    ? new IntType() : new ErrorType("Non-integer types in arithmetic operation");
            case "<", "<=", ">", ">=" -> (leftType instanceof IntType)
                    ? new BoolType() : new ErrorType("Non-integer types in comparison operation");
            case "==", "!=" -> (leftType instanceof IntType || leftType instanceof BoolType)
                    ? new BoolType() : new ErrorType("Non-integer or non-boolean types in equality operation");
            case "&&", "||" -> (leftType instanceof BoolType)
                    ? new BoolType() : new ErrorType("Non-boolean types in logical operation");
            default -> new ErrorType("Unknown operator: " + operator);
        };
    }

    @Override
    public List<SemanticError> checkSemantics(SymbolTable st, int nesting) {
        List<SemanticError> errors = new ArrayList<>(left.checkSemantics(st, nesting));
        errors.addAll(right.checkSemantics(st, nesting));
        return errors;
    }

    @Override
    public String codeGeneration() {
        String code = "";
        //codeGen left
        code += left.codeGeneration();
        code += "pushr A0\n";
        //codeGen right
        code += right.codeGeneration();
        code += "popr T1\n";

        //codeGen Operator
        switch (operator) {
            case "+", "-", "*", "/" -> code += codeGenAritmetic();
            //case "<", "<=", ">", ">=";
            //case "==", "!=" -> (leftType instanceof IntType || leftType instanceof BoolType) ? new BoolType() : new ErrorType("Non-integer or non-boolean types in equality operation");
            //case "&&", "||" -> (leftType instanceof BoolType) ? new BoolType() : new ErrorType("Non-boolean types in logical operation");
            default -> new ErrorType("Unknown operator: " + operator);
        };


        return code;
    }

    @Override
    public String toPrint(String indent) {
        return indent + "BinaryOpNode '" + operator + "'\n" +
                left.toPrint(indent + "  ") +
                right.toPrint(indent + "  ");
    }


    private String codeGenAritmetic(){
        String code = "";
        switch (operator) {
            case "+":
                code += "add T1 A0 \n";
                break;
            case "-":
                code += "sub T1 A0\n";
                break;
            case "*":
                code += "mul T1 A0\n";
                break;
            case "/":
                code += "div T1 A0\n";
                break;
            default:
                break;
        }
        return code + "popr A0 \n";
    }
}
