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
    public Type typeCheck() {
        Type expType = exp.typeCheck();

        return switch (operator) {
            case "!" -> (expType instanceof BoolType)
                    ? new BoolType() : new ErrorType("Type Error: Expected boolean type for '!' operator but found: "+expType+" On exp: "+exp.toPrint(""));
            case "-", "+" -> (expType instanceof IntType)
                    ? new IntType() : new ErrorType("Type Error: Expected integer type for unary operator '" + operator + "'");
            default -> new ErrorType("Type Error: Unknown unary operator '" + operator + "'");
        };
    }

    @Override
    public List<SemanticError> checkSemantics(SymbolTable st, int nesting) {
        return exp.checkSemantics(st, nesting);
    }

    @Override
    public String codeGeneration() {
        switch (operator) {
            case "!":
                String true_branch = SimpLanlib.freshLabel();
                String end_branch = SimpLanlib.freshLabel();
                return  "// !exp\n"+
                        exp.codeGeneration()+
                        "storei T1 1\n" +
                        "beq A0 T1 "+true_branch+"\n"+
                        "   storei A0 1\n" +
                        "   b "+ end_branch+"\n"+
                        true_branch+":\n"+
                        "   storei A0 0\n"+
                        end_branch+":\n";
            case "-":
                return  exp.codeGeneration() +
                        "storei T1 0 \n" +
                        "sub T1 A0 \n" +
                        "popr A0\n";
            case "+":
                return exp.codeGeneration();

        };
        return "Errore\n";
    }

    @Override
    public String toPrint(String indent) {
        return indent + "UnaryOpNode '" + operator + "'\n" +
                exp.toPrint(indent + "  ");
    }
}
