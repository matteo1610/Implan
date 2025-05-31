package ast;

import ast.dec.DecNode;
import ast.dec.FunDecNode;
import ast.dec.VarDecNode;
import ast.exp.*;
import ast.stm.*;
import ast.type.BoolType;
import ast.type.IntType;
import ast.type.Type;
import ast.type.VoidType;
import parser.gen.ImpLanBaseVisitor;
import parser.gen.ImpLanParser.*;

import java.util.List;

public class ImpLanVisitorImpl extends ImpLanBaseVisitor<Node> {

    @Override
    public Node visitProg(ProgContext ctx) {
        List<DecNode> decs = extractDecs(ctx.dec());
        List<StmNode> stms = extractStms(ctx.stm());
        Node retExp = visit(ctx.exp());

        return new ProgNode(decs, stms, retExp);
    }

    @Override
    public Node visitVarDec(VarDecContext ctx) {
        String Id = ctx.ID().getText();
        Type returnType = (Type) visit(ctx.type());
        ExpNode exp = (ExpNode) visit(ctx.exp());

        return new VarDecNode(Id, returnType, exp);
    }

    @Override
    public Node visitFunDec(FunDecContext ctx) {
        String id = ctx.ID().getText();
        Type returnType = (Type) visit(ctx.type());
        List<ParamNode> params = extractParams(ctx.param());
        List<DecNode> localDecs = extractDecs(ctx.decs);
        List<StmNode> bodyStms = extractStms(ctx.stms);
        ExpNode retExp = extractReturnExp(ctx);

        return new FunDecNode(id, returnType, params, localDecs, bodyStms, retExp);
    }

    private ExpNode extractReturnExp(FunDecContext ctx) {
        if (ctx.singleExp != null) {
            return (ExpNode) visit(ctx.singleExp);
        } else if (ctx.retExp != null) {
            return (ExpNode) visit(ctx.retExp);
        }
        return null;
    }

    @Override
    public Node visitParam(ParamContext ctx) {
        String id = ctx.ID().getText();
        Type type = (Type) visit(ctx.type());

        return new ParamNode(id, type);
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
        String id = ctx.ID().getText();
        ExpNode exp = (ExpNode) visit(ctx.exp());

        return new AssignNode(id, exp);
    }

    @Override
    public Node visitStmFunCall(StmFunCallContext ctx) {
        String id = ctx.ID().getText();
        List<ExpNode> args = extractExps(ctx.exp());

        return new FunCallNode(id, args);
    }

    @Override
    public Node visitStmIfElse(StmIfElseContext ctx) {
        ExpNode condition = (ExpNode) visit(ctx.exp());
        StmNode thenBranch = (StmNode) visit(ctx.stm(0));
        StmNode elseBranch = (StmNode) visit(ctx.stm(1));

        return new IfNode(condition, thenBranch, elseBranch);
    }

    @Override
    public Node visitStmIF(StmIFContext ctx) {
        ExpNode condition = (ExpNode) visit(ctx.exp());
        StmNode thenBranch = (StmNode) visit(ctx.stm());

        return new IfNode(condition, thenBranch);
    }

    @Override
    public Node visitStmWhile(StmWhileContext ctx) {
        ExpNode condition = (ExpNode) visit(ctx.exp());
        StmNode body = (StmNode) visit(ctx.stm());

        return new WhileNode(condition, body);
    }

    @Override
    public Node visitStmBlock(StmBlockContext ctx) {
        List<DecNode> decs = extractDecs(ctx.dec());
        List<StmNode> stms = extractStms(ctx.stm());

        return new BlockNode(decs, stms);
    }

    @Override
    public Node visitExpSingle(ExpSingleContext ctx) {
        String operator = ctx.op.getText();
        ExpNode exp = (ExpNode) visit(ctx.exp());

        return new UnaryOpNode(operator, exp);
    }

    @Override
    public Node visitExpMul(ExpMulContext ctx) {
        String operator = ctx.op.getText();
        ExpNode left = (ExpNode) visit(ctx.left);
        ExpNode right = (ExpNode) visit(ctx.right);

        return new BinaryOpNode(operator, left, right);
    }

    @Override
    public Node visitExpSum(ExpSumContext ctx) {
        String operator = ctx.op.getText();
        ExpNode left = (ExpNode) visit(ctx.left);
        ExpNode right = (ExpNode) visit(ctx.right);

        return new BinaryOpNode(operator, left, right);
    }

    @Override
    public Node visitExpComp(ExpCompContext ctx) {
        String operator = ctx.op.getText();
        ExpNode left = (ExpNode) visit(ctx.left);
        ExpNode right = (ExpNode) visit(ctx.right);

        return new BinaryOpNode(operator, left, right);
    }

    @Override
    public Node visitExpEq(ExpEqContext ctx) {
        String operator = ctx.op.getText();
        ExpNode left = (ExpNode) visit(ctx.left);
        ExpNode right = (ExpNode) visit(ctx.right);

        return new BinaryOpNode(operator, left, right);
    }

    @Override
    public Node visitExpAnd(ExpAndContext ctx) {
        String operator = ctx.op.getText();
        ExpNode left = (ExpNode) visit(ctx.left);
        ExpNode right = (ExpNode) visit(ctx.right);

        return new BinaryOpNode(operator, left, right);
    }

    @Override
    public Node visitExpOr(ExpOrContext ctx) {
        String operator = ctx.op.getText();
        ExpNode left = (ExpNode) visit(ctx.left);
        ExpNode right = (ExpNode) visit(ctx.right);

        return new BinaryOpNode(operator, left, right);
    }

    @Override
    public Node visitExpPar(ExpParContext ctx) {
        return visit(ctx.exp());
    }

    @Override
    public Node visitExpIfElse(ExpIfElseContext ctx) {
        ExpNode guard = (ExpNode) visit(ctx.guard);
        Node thenBranch = extractThenBranch(ctx);
        Node elseBranch = extractElseBranch(ctx);

        return new IfExpNode(guard, thenBranch, elseBranch);
    }

    private Node extractThenBranch(ExpIfElseContext ctx) {
        if (ctx.thenExp != null) {
            return visit(ctx.thenExp);
        }
        return buildBlock(ctx.thenDecs, ctx.thenStms, ctx.thenRet);
    }

    private Node extractElseBranch(ExpIfElseContext ctx) {
        if (ctx.elseExp != null) {
            return visit(ctx.elseExp);
        }
        return buildBlock(ctx.elseDecs, ctx.elseStms, ctx.elseRet);
    }

    private BlockExpNode buildBlock(List<DecContext> decs, List<StmContext> stms, ExpContext ret) {
        List<DecNode> decNodes = extractDecs(decs);
        List<StmNode> stmNodes = extractStms(stms);
        ExpNode retExp = (ExpNode) visit(ret);

        return new BlockExpNode(decNodes, stmNodes, retExp);
    }

    @Override
    public Node visitExpNum(ExpNumContext ctx) {
        return new IntNode(Integer.parseInt(ctx.NUM().getText()));
    }

    @Override
    public Node visitExpTrue(ExpTrueContext ctx) {
        return new BoolNode(true);
    }

    @Override
    public Node visitExpFalse(ExpFalseContext ctx) {
        return new BoolNode(false);
    }

    @Override
    public Node visitExpId(ExpIdContext ctx) {
        return new IdNode(ctx.ID().getText());
    }

    @Override
    public Node visitExpFunCall(ExpFunCallContext ctx) {
        String id = ctx.ID().getText();
        List<ExpNode> args = extractExps(ctx.exp());

        return new FunCallExpNode(id, args);
    }

    private List<DecNode> extractDecs(List<DecContext> decs) {
        if (decs == null) {
            return List.of();
        }
        return decs.stream().map(d -> (DecNode) visit(d)).toList();
    }

    private List<StmNode> extractStms(List<StmContext> stms) {
        if (stms == null) {
            return List.of();
        }
        return stms.stream().map(s -> (StmNode) visit(s)).toList();
    }

    private List<ParamNode> extractParams(List<ParamContext> params) {
        if (params == null) {
            return List.of();
        }
        return params.stream().map(p -> (ParamNode) visit(p)).toList();
    }

    private List<ExpNode> extractExps(List<ExpContext> exps) {
        if (exps == null) {
            return List.of();
        }
        return exps.stream().map(e -> (ExpNode) visit(e)).toList();
    }
}
