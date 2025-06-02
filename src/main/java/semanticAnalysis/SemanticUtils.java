package semanticAnalysis;

import ast.Node;
import ast.ParamNode;
import ast.dec.DecNode;
import ast.dec.FunDecNode;
import ast.stm.StmNode;
import ast.type.FunctionType;
import ast.type.Type;
import vm.SimpLanlib;

import java.util.ArrayList;
import java.util.List;

public class SemanticUtils {

    /**
     * Pre-visits function declarations to check for duplicates and register them in the symbol table.
     *
     * @param decs        List of declarations to check.
     * @param symbolTable The symbol table to register functions in.
     * @return A list of semantic errors found during the pre-visit.
     */
    public static List<SemanticError> preVisitFunctions(List<DecNode> decs, SymbolTable symbolTable) {
        List<SemanticError> errors = new ArrayList<>();

        for (DecNode dec : decs) {
            if (dec instanceof FunDecNode fun) {
                String id = fun.getId();

                if (symbolTable.topLookup(id) != null) {
                    errors.add(new SemanticError("Function '" + id + "' already declared"));
                } else {
                    List<Type> paramTypes = fun.getParams().stream().map(ParamNode::getType).toList();
                    FunctionType type = new FunctionType(paramTypes, fun.getReturnType());
                    String label = SimpLanlib.freshFunLabel();
                    fun.setLabel(label);
                    symbolTable.addFunction(id, type, 0, 0, label);
                }
            }
        }

        return errors;
    }

    /**
     * Checks the semantics of a block of declarations and statements, including function declarations.
     *
     * @param decs          List of declarations in the block.
     * @param stms          List of statements in the block.
     * @param retExp        Return expression, if any.
     * @param symbolTable   The symbol table to use for semantic checks.
     * @param nesting       Current nesting level.
     * @param increaseNesting Whether to increase the nesting level for this block.
     * @return A list of semantic errors found during the checks.
     */
    public static List<SemanticError> checkSemanticsBlock(List<DecNode> decs, List<StmNode> stms, Node retExp,
                                                          SymbolTable symbolTable, int nesting,
                                                          boolean increaseNesting) {
        symbolTable.enterScope(); // previsit
        List<SemanticError> errors = new ArrayList<>(preVisitFunctions(decs, symbolTable));

        symbolTable.enterScope(); // actual scope
        int currentOffset = 1;
        int targetNesting = increaseNesting ? nesting + 1 : nesting;

        for (DecNode dec : decs) {
            errors.addAll(dec.checkSemantics(symbolTable, targetNesting, currentOffset));
            currentOffset++;
        }

        for (StmNode stm : stms) {
            errors.addAll(stm.checkSemantics(symbolTable, targetNesting));
        }

        if (retExp != null) {
            errors.addAll(retExp.checkSemantics(symbolTable, targetNesting));
        }

        symbolTable.exitScope(); // actual
        symbolTable.exitScope(); // previsit

        return errors;
    }
}
