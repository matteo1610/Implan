package semanticAnalysis;

import ast.dec.DecNode;
import ast.stm.StmNode;
import ast.type.ErrorType;
import ast.type.Type;

import java.util.List;

public class TypeCheckUtils {

    private TypeCheckUtils() {
        throw new UnsupportedOperationException("Utility class");
    }

    /**
     * Type checks a list of declarations and statements.
     *
     * @param decs List of declaration nodes to type check.
     * @param stms List of statement nodes to type check.
     * @return The first encountered error type, or null if no errors are found.
     */
    public static Type typeCheckDeclarationsAndStatements(List<DecNode> decs, List<StmNode> stms) {
        for (DecNode dec : decs) {
            Type type = dec.typeCheck();
            if (type instanceof ErrorType) return type;
        }
        for (StmNode stm : stms) {
            Type type = stm.typeCheck();
            if (type instanceof ErrorType) return type;
        }
        return null;
    }

}
