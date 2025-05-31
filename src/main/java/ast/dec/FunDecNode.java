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
import semanticAnalysis.SymbolTableEntry;
import vm.SimpLanlib;

import java.util.ArrayList;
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
        if (returnExp != null) {
            Type expType = returnExp.typeCheck();
            if (!expType.equals(returnType)) {
                return new ErrorType("Return type mismatch in function " + id);
            }
            
            for (DecNode dec : localDecs) {
                Type decType = dec.typeCheck();
                if (decType instanceof ErrorType) {
                    return decType; // If any local declaration has an error, return ErrorType
                }
            }

            for (StmNode stm : bodyStms) {
                Type stmType = stm.typeCheck();
                if (stmType instanceof ErrorType) {
                    return stmType; // If any statement has an error, return ErrorType
                }
            }
        }

        return new VoidType();
    }

    @Override
    public List<SemanticError> checkSemantics(SymbolTable st, int nesting) {
        return List.of();
    }

    private List<SemanticError> checkSemanticsPrevisit(SymbolTable st) {
        List<SemanticError> errors = new ArrayList<>();
        for (DecNode dec : localDecs) {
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
    public List<SemanticError> checkSemantics(SymbolTable st, int nesting, int offset) {
        List<SemanticError> errors = new ArrayList<>();

        if (st.lookupTop(id) != null) { //verifico se la funzione è in domtop
            errors.add(new SemanticError("Function " + id + " already declared"));
        } else {
            //Creo il tipo della funzione
            List<Type> paramTypes = params.stream().map(ParamNode::getType).toList();
            FunctionType functionType = new FunctionType(paramTypes, returnType);

            st.enterScope(); //ambiente per la previsita
            errors.addAll(checkSemanticsPrevisit(st));

            st.enterScope(); //aggiungiamo ambiente vuoto per la funzione
            int parOffset = 1;
            for (ParamNode dec : params){ //aggiungiamo i parametri alla ST
                if (!st.addVariable(dec.getId(), dec.getType(), parOffset, nesting+1)) {
                    errors.add(new SemanticError(dec.getId() + "Already declared in function " + id));
                }
                parOffset++;
            }
            parOffset++; //aumentiamo l'offset di uno poichè nell'AR è presente il Return Address
            //aggiungiamo le dichiarazioni locali
            for (DecNode dec : localDecs){
                errors.addAll(dec.checkSemantics(st, nesting + 1, parOffset++));
            }
            //checksemantic stmt
            for (StmNode stm : bodyStms) {
                errors.addAll(stm.checkSemantics(st, nesting + 1));
            }
            //checksemantic exp
            if(returnExp != null){
                errors.addAll(returnExp.checkSemantics(st, nesting + 1));
            }
            st.exitScope(); //scope funzione
            st.exitScope(); //scope previsita
            //aggiungiamo il tipo della funzione a ST
            st.addFunction(id, functionType, offset, nesting, label);
        }
        return errors;
    }

    @Override
    public String codeGeneration() {
        String decsCode ="";
        for(DecNode dec: localDecs){
            decsCode += dec.codeGeneration();
        }
        String stmsCode ="";
        for(StmNode stm : bodyStms){
            stmsCode += stm.codeGeneration();
        }
        String expCode ="";
        if(returnExp != null)
            expCode = returnExp.codeGeneration();
        SimpLanlib.putCode(
                label+":\n"+
                "pushr RA\n" +
                decsCode+
                stmsCode+
                expCode+
                "//removing local variables\n"+
                "addi SP "+localDecs.size()+"\n"+
                "//resuming stack\n"+
                "popr RA\n" +
                "addi SP "+params.size()+"\n"+
                "pop\n"+
                "popr FP\n"+
                "move FP AL\n"+
                "subi AL 1\n"+
                "rsub RA\n");

        return "push "+label+"\n";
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
