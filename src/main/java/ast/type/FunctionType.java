package ast.type;

import java.util.List;

public class FunctionType extends Type {
    private final List<Type> paramTypes;
    private final Type returnType;

    public FunctionType(List<Type> paramTypes, Type returnType) {
        this.paramTypes = paramTypes;
        this.returnType = returnType;
    }

    public List<Type> getParamTypes() {
        return paramTypes;
    }

    public Type getReturnType() {
        return returnType;
    }

    @Override
    public String toPrint(String indent) {
        return indent + "FunctionType(" + paramTypes + " -> " + returnType + ")";
    }

}
