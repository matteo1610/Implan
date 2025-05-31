package ast;

import ast.dec.DecNode;
import ast.dec.FunDecNode;
import ast.stm.StmNode;
import ast.type.ErrorType;
import ast.type.FunctionType;
import ast.type.Type;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTable;
import semanticAnalysis.SymbolTableEntry;
import vm.SimpLanlib;

import java.util.ArrayList;
import java.util.List;

public class ProgNode implements Node {
    private final List<DecNode> decs;
    private final List<StmNode> stms;
    private final Node retExp;

    public ProgNode(List<DecNode> decs, List<StmNode> stms, Node retExp) {
        this.decs = decs;
        this.stms = stms;
        this.retExp = retExp;
    }

    @Override
    public Type typeCheck() {
        for (DecNode dec : decs) {
            Type type = dec.typeCheck();
            if (type instanceof ErrorType) {
                return type; // If any declaration has an error, return ErrorType
            }
        }

        for (StmNode stm : stms) {
            Type type = stm.typeCheck();
            if (type instanceof ErrorType) {
                return type; // If any statement has an error, return ErrorType
            }
        }

        return retExp.typeCheck();
    }

    @Override
    public List<SemanticError> checkSemantics(SymbolTable st, int nesting) {
        st.enterScope(); //ambiente della previsita
        List<SemanticError> errors = new ArrayList<>(checkSemanticsPrevisit(st));
        st.enterScope(); //aggiungiamo un ambiente vuoto
        int currentOffset = 1;
        for (DecNode dec : decs) {
            errors.addAll(dec.checkSemantics(st, nesting, currentOffset));
            currentOffset++;
        }

        for(StmNode stm : stms) {
            errors.addAll(stm.checkSemantics(st, nesting));
        }

        errors.addAll(retExp.checkSemantics(st, nesting));

        //

        return errors;
    }

    private List<SemanticError> checkSemanticsPrevisit(SymbolTable st) {
        List<SemanticError> errors = new ArrayList<>();
        for (DecNode dec : decs) {
            if (dec instanceof FunDecNode) {
                SymbolTableEntry entry = st.lookupTop(((FunDecNode) dec).getId());
                if (entry != null) {
                    errors.add(new SemanticError("Function " + ((FunDecNode) dec).getId() + " already declared"));
                } else {
                    List<Type> paramTypes = ((FunDecNode) dec).getParams().stream().map(ParamNode::getType).toList();
                    Type returnType = ((FunDecNode) dec).getReturnType();
                    FunctionType functionType = new FunctionType(paramTypes, returnType);
                    ((FunDecNode) dec).setLabel(SimpLanlib.freshFunLabel());
                    st.addFunction(((FunDecNode) dec).getId(), functionType, 0, 0, ((FunDecNode) dec).getLabel());
                }
            }
        }
        return errors;
    }

    @Override
    public String codeGeneration() {
        String code =   "// stack init\n" +
                        "move SP FP\n" +
                        "pushr FP\n"+
                        "move SP AL\n" +
                        "pushr AL\n\n";
        //codegen dec
        for(DecNode dec: decs){
            code += dec.codeGeneration();
        }
        //codegen stm
        for(StmNode stm : stms) {
            code += stm.codeGeneration();
        }
        //codegen exp
        code += retExp.codeGeneration();

        code += "//clearing stack\n" +
                "addi SP "+(decs.size()+2)+"\n";

        code += "halt\n";
        code += SimpLanlib.getCode();
        return code;
    }

    @Override
    public String toPrint(String indent) {
        return indent + "Prog\n" +
                decs.stream().map(d -> d.toPrint(indent + "  ")).reduce("", String::concat) +
                stms.stream().map(s -> s.toPrint(indent + "  ")).reduce("", String::concat) +
                retExp.toPrint(indent + "  ");
    }
}
