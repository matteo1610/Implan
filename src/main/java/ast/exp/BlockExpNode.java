package ast.exp;

import ast.ParamNode;
import ast.dec.DecNode;
import ast.dec.FunDecNode;
import ast.stm.StmNode;
import ast.type.ErrorType;
import ast.type.FunctionType;
import ast.type.Type;
import ast.type.VoidType;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTable;
import semanticAnalysis.SymbolTableEntry;
import vm.SimpLanlib;

import java.util.ArrayList;
import java.util.List;

public class BlockExpNode extends ExpNode {
    private final List<DecNode> decs;
    private final List<StmNode> stms;
    private final ExpNode retExp;

    public BlockExpNode(List<DecNode> decs, List<StmNode> stms, ExpNode retExp) {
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
        st.enterScope(); //ambiente previsita
        List<SemanticError> errors = new ArrayList<>(checkSemanticsPrevisit(st));

        st.enterScope();
        int currentOffset = 1;
        for (DecNode dec : decs) {
            errors.addAll(dec.checkSemantics(st, nesting + 1, currentOffset));
            currentOffset++; //offset sia per variabili che per funzioni
        }

        for (StmNode stm : stms) {
            errors.addAll(stm.checkSemantics(st, nesting + 1));
        }

        errors.addAll(retExp.checkSemantics(st, nesting + 1));

        st.exitScope(); //ambiente postvisit
        st.exitScope(); //ambiente previsita

        return errors;
    }

    private List<SemanticError> checkSemanticsPrevisit(SymbolTable st){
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
        String code =   "pushr FP\n" +
                        "pushr AL\n";
        for(DecNode dec: decs){
            code += dec.codeGeneration();
        }
        code+= "move SP FP\n";
        code+= "addi FP "+(decs.size()+2)+"\n";
        code+= "move FP AL\n";
        code+= "subi AL 1\n";

        //codegen stm
        for(StmNode stm: stms){
            code += stm.codeGeneration();
        }
        //codegen exp
        code += retExp.codeGeneration();

        code += "addi SP "+decs.size()+"\n";
        code += "popr AL\n";
        code += "popr FP\n";
        return code;
    }

    @Override
    public String toPrint(String indent) {
        return indent + "BlockNode\n" +
                decs.stream().map(d -> d.toPrint(indent + "  ")).reduce("", String::concat) +
                stms.stream().map(s -> s.toPrint(indent + "  ")).reduce("", String::concat) +
                (retExp != null ? retExp.toPrint(indent + "  ") : "");
    }
}
