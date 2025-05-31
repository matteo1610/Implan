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
    public Type typeCheck() {
        Type conditionType = condition.typeCheck();
        if (!(conditionType instanceof BoolType)) {
            return new ErrorType("Condition in if statement must be of type Bool, found: " + conditionType);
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
    public List<SemanticError> checkSemantics(SymbolTable st, int nesting) {
        List<SemanticError> errors = new ArrayList<>(condition.checkSemantics(st, nesting));
        errors.addAll(thenBranch.checkSemantics(st, nesting));
        if (elseBranch != null) {
            errors.addAll(elseBranch.checkSemantics(st, nesting));
        }
        return errors;
    }

    @Override
    public String codeGeneration() {
        String false_branch = SimpLanlib.freshLabel();
        String end_branch = SimpLanlib.freshLabel();

        String elseCode = "";
        if(elseBranch != null)
            elseCode = elseBranch.codeGeneration();

        return  condition.codeGeneration()+
                "storei T1 0\n"+
                "beq A0 T1 "+false_branch+"\n"+
                "//true branch\n"+
                thenBranch.codeGeneration()+
                "b "+end_branch+"\n"+
                false_branch+":\n"+
                elseCode +
                end_branch+":\n";
    }

    @Override
    public String toPrint(String indent) {
        return indent + "IfElseNode\n" +
                condition.toPrint(indent + "  ") +
                thenBranch.toPrint(indent + "  ") +
                (elseBranch != null ? elseBranch.toPrint(indent + "  ") : "");
    }
}
