package ast.stm;

import ast.exp.ExpNode;
import ast.type.ErrorType;
import ast.type.Type;
import ast.type.VoidType;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTableEntry;
import semanticAnalysis.SymbolTable;

import java.util.ArrayList;
import java.util.List;

public class AssignNode extends StmNode {
    private final String id;
    private final ExpNode exp;
    private Type type;
    private int offset;
    private int nesting;
    private int currentNesting;

    public AssignNode(String id, ExpNode exp) {
        this.id = id;
        this.exp = exp;
    }

    @Override
    public Type typeCheck() {
        Type expType = exp.typeCheck();
        if (expType.equals(type)) {
            return new VoidType();
        }
        return new ErrorType("Type mismatch in assignment: expected " + type + ", found " + expType);
    }

    @Override
    public List<SemanticError> checkSemantics(SymbolTable st, int nesting) {
        SymbolTableEntry entry = st.lookup(id);
        List<SemanticError> errors = new ArrayList<>(exp.checkSemantics(st, nesting));
        if (entry == null || entry.isFunction()) {
            return List.of(new SemanticError("Variable " + id + " not declared or is a function"));
        }
        type = entry.type();
        offset = entry.offset();
        this.nesting = entry.nestingLevel();
        currentNesting = nesting;
        errors.addAll(exp.checkSemantics(st, nesting));
        return errors;
    }

    @Override
    public String codeGeneration() {
        String code = exp.codeGeneration() +
                    "move AL T1\n";
        for(int i=0; i<currentNesting-nesting; i++)
            code += "store T1 0(T1)\n";

        code += "load A0 -"+offset+"(T1)\n";
        return code;
    }

    @Override
    public String toPrint(String indent) {
        return indent + "Assign: " + id + "\n" +
                exp.toPrint(indent + "  ");
    }
}
