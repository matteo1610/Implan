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
    private int declarationNesting;
    private int currentNesting;

    public AssignNode(String id, ExpNode exp) {
        this.id = id;
        this.exp = exp;
    }

    @Override
    public List<SemanticError> checkSemantics(SymbolTable symbolTable, int nesting) {
        SymbolTableEntry entry = symbolTable.lookup(id);
        List<SemanticError> errors = new ArrayList<>(exp.checkSemantics(symbolTable, nesting));

        if (entry == null || entry.isFunction()) {
            errors.add(new SemanticError("Variable '" + id + "' not declared or is a function"));
        } else {
            type = entry.type();
            offset = entry.offset();
            declarationNesting = entry.nestingLevel();
            currentNesting = nesting;
        }

        return errors;
    }

    @Override
    public Type typeCheck() {
        Type expType = exp.typeCheck();
        if (!expType.equals(type)) {
            return new ErrorType("Type mismatch in assignment to variable '" + id + "': expected " + type + ", found " +
                    expType);
        }
        return new VoidType();
    }

    @Override
    public String codeGeneration() {
        return exp.codeGeneration() +
                "move AL T1\n" +
                "store T1 0(T1)\n".repeat(Math.max(0, currentNesting - declarationNesting)) +
                "load A0 -" + offset + "(T1)\n";
    }

    @Override
    public String toPrint(String indent) {
        return indent + "Assign: " + id + "\n" +
                exp.toPrint(indent + "  ");
    }
}
