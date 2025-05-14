package ast;

import parser.gen.ImpLanBaseVisitor;
import parser.gen.ImpLanParser.*;

import java.util.ArrayList;
import java.util.List;

public class ImpLanBaseVisitorImpl extends ImpLanBaseVisitor<Node> {

    @Override
    public Node visitProg(ProgContext ctx) {
        List<Node> decls = new ArrayList<>();
        List<Node> stms = new ArrayList<>();

        for (var decCtx : ctx.dec()) {
            decls.add(visit(decCtx));
        }

        for (var stmCtx : ctx.stm()) {
            stms.add(visit(stmCtx));
        }

        Node retExp = visit(ctx.exp());

        return new ProgNode(decls, stms, retExp);
    }

    @Override
    public Node visitFunDec(FunDecContext ctx) {
        return new DecNode();
    }

    @Override
    public Node visitVarDec(VarDecContext ctx) {
        String Id = ctx.ID().getText();
        Type type = (Type) visit(ctx.type());
        ExpNode exp = (ExpNode) visit(ctx.exp());

        return new VarNode(Id, type, exp);
    }

    @Override
    public Node visitType(TypeContext ctx) {

        return switch (ctx.getText()) {
            case "int" -> new IntType();
            case "bool" -> new BoolType();
            case "void" -> new VoidType();
            default -> throw new RuntimeException("Unknown type");
        };
    }

    @Override
    public Node visitStmAssign(StmAssignContext ctx) {
        return new StmNode();
    }

    @Override
    public Node visitStmFunCall(StmFunCallContext ctx) {
        return new StmNode();
    }

    @Override
    public Node visitStmIfElse(StmIfElseContext ctx) {
        return new StmNode();
    }

    @Override
    public Node visitStmIF(StmIFContext ctx) {
        return new StmNode();
    }

    @Override
    public Node visitStmWhile(StmWhileContext ctx) {
        return new StmNode();
    }

    @Override
    public Node visitStmBlock(StmBlockContext ctx) {
        return new StmNode();
    }

    @Override
    public Node visitExpSingle(ExpSingleContext ctx) {
        return new ExpNode();
    }

    @Override
    public Node visitExpMul(ExpMulContext ctx) {
        return new ExpNode();
    }

    @Override
    public Node visitExpSum(ExpSumContext ctx) {
        return new ExpNode();
    }

    @Override
    public Node visitExpComp(ExpCompContext ctx) {
        return new ExpNode();
    }

    @Override
    public Node visitExpEq(ExpEqContext ctx) {
        return new ExpNode();
    }

    @Override
    public Node visitExpAnd(ExpAndContext ctx) {
        return new ExpNode();
    }

    @Override
    public Node visitExpOr(ExpOrContext ctx) {
        return new ExpNode();
    }

    @Override
    public Node visitExpPar(ExpParContext ctx) {
        return new ExpNode();
    }

    @Override
    public Node visitExpIfElse(ExpIfElseContext ctx) {
        return new ExpNode();
    }

    @Override
    public Node visitExpNum(ExpNumContext ctx) {
        return new ExpNode();
    }

    @Override
    public Node visitExpTrue(ExpTrueContext ctx) {
        return new ExpNode();
    }

    @Override
    public Node visitExpFalse(ExpFalseContext ctx) {
        return new ExpNode();
    }

    @Override
    public Node visitExpId(ExpIdContext ctx) {
        return new ExpNode();
    }

    @Override
    public Node visitExpFunCall(ExpFunCallContext ctx) {
        return new ExpNode();
    }
}
