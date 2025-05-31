package ast.exp;

import ast.Node;
import ast.type.BoolType;
import ast.type.ErrorType;
import ast.type.Type;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTable;
import vm.SimpLanlib;

import java.util.ArrayList;
import java.util.List;

public class IfExpNode extends ExpNode {
    private final ExpNode guard;
    private final Node thenBranch;
    private final Node elseBranch;

    public IfExpNode(ExpNode guard, Node thenBranch, Node elseBranch) {
        this.guard = guard;
        this.thenBranch = thenBranch;
        this.elseBranch = elseBranch;
    }

    @Override
    public Type typeCheck() {
        Type guardType = guard.typeCheck();
        if (!(guardType instanceof BoolType)) {
            return new ErrorType("Guard expression must be of type Bool");
        }

        Type thenType = thenBranch.typeCheck();
        Type elseType = elseBranch.typeCheck();
        if (thenType.equals(elseType)) {
            return thenType;
        }
        return new ErrorType("Then and else branches must have the same type");
    }

    @Override
    public String codeGeneration() {
        String false_branch = SimpLanlib.freshLabel();
        String end_branch = SimpLanlib.freshLabel();

        return  guard.codeGeneration()+
                "storei T1 0\n"+
                "beq A0 T1 "+false_branch+"\n"+
                "//true branch\n"+
                thenBranch.codeGeneration()+
                "b "+end_branch+"\n"+
                false_branch+":\n"+
                elseBranch.codeGeneration() +
                end_branch+":\n";
    }

    @Override
    public List<SemanticError> checkSemantics(SymbolTable st, int nesting) {
        List<SemanticError> errors = new ArrayList<>(guard.checkSemantics(st, nesting));
        errors.addAll(thenBranch.checkSemantics(st, nesting));
        errors.addAll(elseBranch.checkSemantics(st, nesting));
        return errors;
    }

    @Override
    public String toPrint(String indent) {
        return indent + "IfExpNode\n" +
                guard.toPrint(indent + "  ") +
                thenBranch.toPrint(indent + "  ") +
                elseBranch.toPrint(indent + "  ");
    }
}
