package ast;

public class VarNode extends DecNode {
    private final String id;
    private final Type type;
    private final ExpNode exp;

    public VarNode(String id, Type type, ExpNode exp) {
        this.id = id;
        this.type = type;
        this.exp = exp;
    }

    @Override
    public Type typeCheck() {
        if (!(exp.typeCheck() instanceof ErrorType) && !(type.getClass().equals(exp.typeCheck().getClass()))) {
            System.out.println("Type Error: mismatched type in declaration of '" + id + "'");
            return new ErrorType();
        }
        return new VoidType();
    }

    @Override
    public String codeGeneration() {
        return null;
    }

    @Override
    public String toPrint(String indent) {
        return indent + "Var:" + id + ": " +
                type.toPrint("") +
                exp.toPrint(indent + "  ");
    }
}
