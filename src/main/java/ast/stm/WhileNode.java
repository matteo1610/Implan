package ast.stm;

import ast.exp.ExpNode;
import ast.type.BoolType;
import ast.type.ErrorType;
import ast.type.Type;
import ast.type.VoidType;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTable;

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
    public Type typeCheck() {
        Type conditionType = condition.typeCheck();
        if (!(conditionType instanceof BoolType)) {
            return new ErrorType("Condition of while loop must be of type Bool, found: " + conditionType);
        }

        Type bodyType = body.typeCheck();
        if (bodyType instanceof ErrorType) {
            return bodyType;
        }
        return new VoidType();
    }

    @Override
    public List<SemanticError> checkSemantics(SymbolTable st, int nesting) {
        List<SemanticError> errors = new ArrayList<>(condition.checkSemantics(st, nesting));
        errors.addAll(body.checkSemantics(st, nesting));
        return errors;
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
