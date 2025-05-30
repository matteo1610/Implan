package ast.stm;

import ast.exp.ExpNode;
import ast.type.BoolType;
import ast.type.ErrorType;
import ast.type.Type;
import ast.type.VoidType;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTable;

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
    public Type typeCheck(SymbolTable symbolTable) {
        if (!(condition.typeCheck(symbolTable) instanceof BoolType)) {
            return new ErrorType(); // Condition isn't a boolean
        }

        if (thenBranch.typeCheck(symbolTable) instanceof ErrorType) {
            return new ErrorType(); // Error in then branch
        }

        if (elseBranch != null && elseBranch.typeCheck(symbolTable) instanceof ErrorType) {
            return new ErrorType(); // Error in else branch
        }
        return new VoidType();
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
        return indent + "IfElseNode\n" +
                condition.toPrint(indent + "  ") +
                thenBranch.toPrint(indent + "  ") +
                (elseBranch != null ? elseBranch.toPrint(indent + "  ") : "");
    }
}
