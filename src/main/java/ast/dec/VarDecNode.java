package ast.dec;

import ast.exp.ExpNode;
import ast.type.ErrorType;
import ast.type.VoidType;
import ast.type.Type;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTable;

import java.util.ArrayList;
import java.util.List;

public class VarDecNode extends DecNode {
    private final String id;
    private final Type type;
    private final ExpNode exp;

    public VarDecNode(String id, Type type, ExpNode exp) {
        this.id = id;
        this.type = type;
        this.exp = exp;
    }

    @Override
    public Type typeCheck() {
        Type expType = exp.typeCheck();
        if (!expType.equals(type)) {
            return new ErrorType("Type Error: incompatible type of expression for variable" + id);
        }
        return new VoidType();
    }

    @Override
    public List<SemanticError> checkSemantics(SymbolTable st, int nesting) {
        return List.of();
    }

    @Override
    public List<SemanticError> checkSemantics(SymbolTable st, int nesting, int offset) {
        List<SemanticError> errors = new ArrayList<>();

        if (st.lookupTop(id) != null) {
            errors.add(new SemanticError(id + " Already declared"));
        } else {
            errors.addAll(exp.checkSemantics(st, nesting));
            st.addVariable(id, type, offset, nesting);
        }

        return errors;
    }

    @Override
    public String codeGeneration() {
        return  exp.codeGeneration()+"\n"+
                "pushr A0\n";
    }

    @Override
    public String toPrint(String indent) {
        return indent + "Var: " + id + ": " +
                type.toPrint("") +
                exp.toPrint(indent + "  ");
    }
}
