package ast.dec;

import ast.ParamNode;
import ast.exp.ExpNode;
import ast.stm.StmNode;
import ast.type.ErrorType;
import ast.type.FunctionType;
import ast.type.Type;
import ast.type.VoidType;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTable;

import java.util.List;

public class FunDecNode extends DecNode {
    private final String id;
    private final Type returnType;
    private final List<ParamNode> params;
    private final List<DecNode> localDecs;
    private final List<StmNode> bodyStms;
    private final ExpNode returnExp;
    private String label;
    // FunctionType da usare direttamente in checkSemantics

    public FunDecNode(String id, Type returnType, List<ParamNode> params, List<DecNode> localDecs,
                      List<StmNode> bodyStms, ExpNode returnExp) {
        this.id = id;
        this.returnType = returnType;
        this.params = params;
        this.localDecs = localDecs;
        this.bodyStms = bodyStms;
        this.returnExp = returnExp;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    @Override
    public Type typeCheck(SymbolTable symbolTable) {
        if(!symbolTable.addFunction(id, buildFunctionType(), 0, label)) {
            return new ErrorType("Function " + id + " already declared");
        }

        symbolTable.enterScope();
        registerParams(symbolTable);
        registerLocalDeclarations(symbolTable);
        typeCheckBodyStatements(symbolTable);
        symbolTable.exitScope();

        if (!returnType.equals(returnExp.typeCheck(symbolTable))) {
            return new ErrorType("Return type mismatch in function " + id);
        }
        return new VoidType();
    }

    private FunctionType buildFunctionType() {
        List<Type> paramTypes = params.stream().map(ParamNode::getType).toList();
        return new FunctionType(paramTypes, returnType);
    }

    private void registerParams(SymbolTable table) {
        int offset = 1;
        for (ParamNode param : params) {
            table.addVariable(param.getId(), param.getType(), offset++);
        }
    }

    private void registerLocalDeclarations(SymbolTable table) {
        int offset = -1;
        for (DecNode dec : localDecs) {
            if (dec instanceof VarDecNode varDec) {
                varDec.setOffset(offset--);
            }
            dec.typeCheck(table);
        }
    }

    private void typeCheckBodyStatements(SymbolTable table) {
        bodyStms.forEach(stm -> stm.typeCheck(table));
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
        return indent + "FunDecNode " + id + " : " +
                returnType.toPrint("") +
                params.stream().map(p -> p.toPrint(indent + "  ")).reduce("", String::concat) +
                localDecs.stream().map(d -> d.toPrint(indent + "  ")).reduce("", String::concat) +
                bodyStms.stream().map(s -> s.toPrint(indent + "  ")).reduce("", String::concat) +
                (returnExp != null ? returnExp.toPrint(indent + "  ") : "");
    }
}
