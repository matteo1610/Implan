package ast.dec;

import ast.exp.ExpNode;
import ast.type.VoidType;
import ast.type.ErrorType;
import ast.type.Type;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTable;

import java.util.List;

public class VarDecNode extends DecNode {
    private final String id;
    private final Type type;
    private final ExpNode exp;
    private int offset;

    public VarDecNode(String id, Type type, ExpNode exp) {
        this.id = id;
        this.type = type;
        this.exp = exp;
    }

    public void setOffset(int offset) {
        this.offset = offset;
    }

    @Override
    public Type typeCheck(SymbolTable symbolTable) {
        Type expType = exp.typeCheck(symbolTable);
        if (!type.equals(expType) || !symbolTable.addVariable(id, type, offset)) {
            return new ErrorType(); // Type mismatch or variable already declared
        }
        return new VoidType();
    }

    @Override
    public List<SemanticError> checkSemantics(SymbolTable st) {
        return List.of();
    }

    @Override
    public String codeGeneration() {
        return null;
    }

    @Override
    public String toPrint(String indent) {
        return indent + "Var: " + id + ": " +
                type.toPrint("") +
                exp.toPrint(indent + "  ");
    }
}
