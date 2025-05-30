package ast.stm;

import ast.exp.ExpNode;
import ast.type.BoolType;
import ast.type.ErrorType;
import ast.type.Type;
import ast.type.VoidType;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTable;

import java.util.List;

public class WhileNode extends StmNode {
    private final ExpNode condition;
    private final StmNode body;

    public WhileNode(ExpNode condition, StmNode body) {
        this.condition = condition;
        this.body = body;
    }

    @Override
    public Type typeCheck(SymbolTable symbolTable) {
        if (!(condition.typeCheck(symbolTable) instanceof BoolType)) {
            return new ErrorType("Condition isn't a boolean");
        }

        if (body.typeCheck(symbolTable) instanceof ErrorType) {
            return new ErrorType("Error in body of while loop");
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
        return indent + "WhileNode\n" +
                condition.toPrint(indent + "  ") +
                body.toPrint(indent + "  ");
    }
}
