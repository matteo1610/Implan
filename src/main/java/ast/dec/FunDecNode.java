package ast.dec;

import ast.ParamNode;
import ast.exp.ExpNode;
import ast.stm.StmNode;
import ast.type.ErrorType;
import ast.type.FunctionType;
import ast.type.Type;
import ast.type.VoidType;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SemanticUtils;
import semanticAnalysis.SymbolTable;
import semanticAnalysis.TypeCheckUtils;
import vm.SimpLanlib;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class FunDecNode extends DecNode {
    private final String id;
    private final Type returnType;
    private final List<ParamNode> params;
    private final List<DecNode> localDecs;
    private final List<StmNode> bodyStms;
    private final ExpNode returnExp;
    private String label;

    public FunDecNode(String id, Type returnType, List<ParamNode> params, List<DecNode> localDecs,
                      List<StmNode> bodyStms, ExpNode returnExp) {
        this.id = id;
        this.returnType = returnType;
        this.params = params;
        this.localDecs = localDecs;
        this.bodyStms = bodyStms;
        this.returnExp = returnExp;
    }

    public String getId() {
        return id;
    }

    public Type getReturnType() {
        return returnType;
    }

    public List<ParamNode> getParams() {
        return params;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    @Override
    public Type typeCheck() {
        Type errorType = TypeCheckUtils.typeCheckDeclarationsAndStatements(localDecs, bodyStms);
        if (errorType != null) {
            return errorType;
        }

        if (returnExp != null) {
            Type expType = returnExp.typeCheck();
            if (!expType.equals(returnType)) {
                return new ErrorType("Return type mismatch in function " + id);
            }
        }

        return new VoidType();
    }

    @Override
    public List<SemanticError> checkSemantics(SymbolTable symbolTable, int nesting, int offset) {
        List<SemanticError> errors = new ArrayList<>();

        if (symbolTable.topLookup(id) != null) {
            errors.add(new SemanticError("Function " + id + " already declared"));
            return errors;
        }

        // Define the function type from parameters and return type
        List<Type> paramTypes = params.stream().map(ParamNode::getType).toList();
        FunctionType functionType = new FunctionType(paramTypes, returnType);

        symbolTable.enterScope(); // first scope: to allow mutual recursion among local functions
        errors.addAll(SemanticUtils.preVisitFunctions(localDecs, symbolTable));
        symbolTable.enterScope(); // second scope: actual environment for parameters and local declarations
        int currentOffset = 1;

        for (ParamNode param : params) {
            if (!symbolTable.addVariable(param.getId(), param.getType(), currentOffset, nesting + 1)) {
                errors.add(new SemanticError("Parameter " + param.getId() + " already declared in function " + id));
            }
            currentOffset++;
        }
        currentOffset++; // reserve space for return address

        for (DecNode dec : localDecs) {
            errors.addAll(dec.checkSemantics(symbolTable, nesting + 1, currentOffset++));
        }
        for (StmNode stm : bodyStms) {
            errors.addAll(stm.checkSemantics(symbolTable, nesting + 1));
        }
        if (returnExp != null) {
            errors.addAll(returnExp.checkSemantics(symbolTable, nesting + 1));
        }

        symbolTable.exitScope(); // exit function's execution scope
        symbolTable.exitScope(); // exit previsit scope

        symbolTable.addFunction(id, functionType, offset, nesting, label);

        return errors;
    }

    @Override
    public String codeGeneration() {
        String decsCode = localDecs.stream().map(DecNode::codeGeneration).collect(Collectors.joining());
        String stmsCode = bodyStms.stream().map(StmNode::codeGeneration).collect(Collectors.joining());
        String expCode = (returnExp != null) ? returnExp.codeGeneration() : "";

        SimpLanlib.putCode( // put full function body with label and prologue/epilogue
                label + ":\n" +
                        "// function prologue\n" +
                        "pushr RA\n" + // save return address
                        decsCode +
                        stmsCode +
                        expCode +
                        "\n// remove local variables\n" +
                        "addi SP " + localDecs.size() + "\n" +
                        "\n// function epilogue\n" +
                        "popr RA\n" +
                        "addi SP " + params.size() + "\n" +
                        "pop\n" +             // discard return value
                        "popr FP\n" +
                        "move FP AL\n" +
                        "subi AL 1\n" +       // restore AL to caller's value
                        "rsub RA\n"           // return to caller
        );

        return "push " + label + "\n"; // push function label address as a result of this declaration
    }

    @Override
    public String toPrint(String indent) {
        return indent + "FunDecNode " + id + " : " + returnType.toPrint("") +
                params.stream().map(p -> p.toPrint(indent + "  ")).reduce("", String::concat) +
                localDecs.stream().map(d -> d.toPrint(indent + "  ")).reduce("", String::concat) +
                bodyStms.stream().map(s -> s.toPrint(indent + "  ")).reduce("", String::concat) +
                (returnExp != null ? returnExp.toPrint(indent + "  ") : "");
    }
}
