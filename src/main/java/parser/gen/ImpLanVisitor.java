// Generated from /Users/matteocardellini/Library/CloudStorage/OneDrive-AlmaMaterStudiorumUniversitàdiBologna/ExamsToDo/COMPLEMENTI DI LINGUAGGI DI PROGRAMMAZIONE/Project/official/ImpLan/src/main/java/parser/ImpLan.g4 by ANTLR 4.13.2
package parser.gen;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link ImpLanParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface ImpLanVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link ImpLanParser#prog}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProg(ImpLanParser.ProgContext ctx);
	/**
	 * Visit a parse tree produced by the {@code varDec}
	 * labeled alternative in {@link ImpLanParser#dec}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarDec(ImpLanParser.VarDecContext ctx);
	/**
	 * Visit a parse tree produced by the {@code funDec}
	 * labeled alternative in {@link ImpLanParser#dec}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunDec(ImpLanParser.FunDecContext ctx);
	/**
	 * Visit a parse tree produced by {@link ImpLanParser#param}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParam(ImpLanParser.ParamContext ctx);
	/**
	 * Visit a parse tree produced by {@link ImpLanParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType(ImpLanParser.TypeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code stmAssign}
	 * labeled alternative in {@link ImpLanParser#stm}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStmAssign(ImpLanParser.StmAssignContext ctx);
	/**
	 * Visit a parse tree produced by the {@code stmFunCall}
	 * labeled alternative in {@link ImpLanParser#stm}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStmFunCall(ImpLanParser.StmFunCallContext ctx);
	/**
	 * Visit a parse tree produced by the {@code stmIfElse}
	 * labeled alternative in {@link ImpLanParser#stm}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStmIfElse(ImpLanParser.StmIfElseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code stmIF}
	 * labeled alternative in {@link ImpLanParser#stm}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStmIF(ImpLanParser.StmIFContext ctx);
	/**
	 * Visit a parse tree produced by the {@code stmWhile}
	 * labeled alternative in {@link ImpLanParser#stm}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStmWhile(ImpLanParser.StmWhileContext ctx);
	/**
	 * Visit a parse tree produced by the {@code stmBlock}
	 * labeled alternative in {@link ImpLanParser#stm}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStmBlock(ImpLanParser.StmBlockContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expSingle}
	 * labeled alternative in {@link ImpLanParser#exp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpSingle(ImpLanParser.ExpSingleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expNum}
	 * labeled alternative in {@link ImpLanParser#exp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpNum(ImpLanParser.ExpNumContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expIfElse}
	 * labeled alternative in {@link ImpLanParser#exp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpIfElse(ImpLanParser.ExpIfElseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expTrue}
	 * labeled alternative in {@link ImpLanParser#exp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpTrue(ImpLanParser.ExpTrueContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expSum}
	 * labeled alternative in {@link ImpLanParser#exp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpSum(ImpLanParser.ExpSumContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expOr}
	 * labeled alternative in {@link ImpLanParser#exp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpOr(ImpLanParser.ExpOrContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expComp}
	 * labeled alternative in {@link ImpLanParser#exp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpComp(ImpLanParser.ExpCompContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expPar}
	 * labeled alternative in {@link ImpLanParser#exp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpPar(ImpLanParser.ExpParContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expEq}
	 * labeled alternative in {@link ImpLanParser#exp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpEq(ImpLanParser.ExpEqContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expFalse}
	 * labeled alternative in {@link ImpLanParser#exp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpFalse(ImpLanParser.ExpFalseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expMul}
	 * labeled alternative in {@link ImpLanParser#exp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpMul(ImpLanParser.ExpMulContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expAnd}
	 * labeled alternative in {@link ImpLanParser#exp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpAnd(ImpLanParser.ExpAndContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expFunCall}
	 * labeled alternative in {@link ImpLanParser#exp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpFunCall(ImpLanParser.ExpFunCallContext ctx);
	/**
	 * Visit a parse tree produced by the {@code expId}
	 * labeled alternative in {@link ImpLanParser#exp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpId(ImpLanParser.ExpIdContext ctx);
}