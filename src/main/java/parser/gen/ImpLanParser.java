// Generated from /Users/matteocardellini/Library/CloudStorage/OneDrive-AlmaMaterStudiorumUniversitàdiBologna/ExamsToDo/COMPLEMENTI DI LINGUAGGI DI PROGRAMMAZIONE/Project/official/ImpLan/src/main/java/parser/ImpLan.g4 by ANTLR 4.13.2
package parser.gen;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class ImpLanParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		T__9=10, T__10=11, T__11=12, T__12=13, T__13=14, T__14=15, T__15=16, T__16=17, 
		T__17=18, T__18=19, T__19=20, T__20=21, T__21=22, T__22=23, T__23=24, 
		T__24=25, T__25=26, T__26=27, T__27=28, NUM=29, ID=30, WS=31, LINECOMENTS=32, 
		BLOCKCOMENTS=33, ERR=34;
	public static final int
		RULE_prog = 0, RULE_dec = 1, RULE_param = 2, RULE_type = 3, RULE_stm = 4, 
		RULE_exp = 5;
	private static String[] makeRuleNames() {
		return new String[] {
			"prog", "dec", "param", "type", "stm", "exp"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'{'", "'}'", "'='", "';'", "'('", "','", "')'", "'int'", "'bool'", 
			"'void'", "'if'", "'else'", "'while'", "'-'", "'+'", "'!'", "'*'", "'/'", 
			"'>'", "'<'", "'>='", "'<='", "'=='", "'!='", "'&&'", "'||'", "'true'", 
			"'false'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, "NUM", "ID", "WS", "LINECOMENTS", "BLOCKCOMENTS", 
			"ERR"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "ImpLan.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public ImpLanParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgContext extends ParserRuleContext {
		public ExpContext exp() {
			return getRuleContext(ExpContext.class,0);
		}
		public List<DecContext> dec() {
			return getRuleContexts(DecContext.class);
		}
		public DecContext dec(int i) {
			return getRuleContext(DecContext.class,i);
		}
		public List<StmContext> stm() {
			return getRuleContexts(StmContext.class);
		}
		public StmContext stm(int i) {
			return getRuleContext(StmContext.class,i);
		}
		public ProgContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_prog; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ImpLanVisitor ) return ((ImpLanVisitor<? extends T>)visitor).visitProg(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgContext prog() throws RecognitionException {
		ProgContext _localctx = new ProgContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_prog);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(12);
			match(T__0);
			setState(16);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1792L) != 0)) {
				{
				{
				setState(13);
				dec();
				}
				}
				setState(18);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(22);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,1,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(19);
					stm();
					}
					} 
				}
				setState(24);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,1,_ctx);
			}
			setState(25);
			exp(0);
			setState(26);
			match(T__1);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DecContext extends ParserRuleContext {
		public DecContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_dec; }
	 
		public DecContext() { }
		public void copyFrom(DecContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FunDecContext extends DecContext {
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode ID() { return getToken(ImpLanParser.ID, 0); }
		public ExpContext exp() {
			return getRuleContext(ExpContext.class,0);
		}
		public List<ParamContext> param() {
			return getRuleContexts(ParamContext.class);
		}
		public ParamContext param(int i) {
			return getRuleContext(ParamContext.class,i);
		}
		public List<DecContext> dec() {
			return getRuleContexts(DecContext.class);
		}
		public DecContext dec(int i) {
			return getRuleContext(DecContext.class,i);
		}
		public List<StmContext> stm() {
			return getRuleContexts(StmContext.class);
		}
		public StmContext stm(int i) {
			return getRuleContext(StmContext.class,i);
		}
		public FunDecContext(DecContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ImpLanVisitor ) return ((ImpLanVisitor<? extends T>)visitor).visitFunDec(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class VarDecContext extends DecContext {
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode ID() { return getToken(ImpLanParser.ID, 0); }
		public ExpContext exp() {
			return getRuleContext(ExpContext.class,0);
		}
		public VarDecContext(DecContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ImpLanVisitor ) return ((ImpLanVisitor<? extends T>)visitor).visitVarDec(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DecContext dec() throws RecognitionException {
		DecContext _localctx = new DecContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_dec);
		int _la;
		try {
			int _alt;
			setState(68);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,8,_ctx) ) {
			case 1:
				_localctx = new VarDecContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(28);
				type();
				setState(29);
				match(ID);
				setState(30);
				match(T__2);
				setState(31);
				exp(0);
				setState(32);
				match(T__3);
				}
				break;
			case 2:
				_localctx = new FunDecContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(34);
				type();
				setState(35);
				match(ID);
				setState(36);
				match(T__4);
				setState(45);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1792L) != 0)) {
					{
					setState(37);
					param();
					setState(42);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==T__5) {
						{
						{
						setState(38);
						match(T__5);
						setState(39);
						param();
						}
						}
						setState(44);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					}
				}

				setState(47);
				match(T__6);
				setState(48);
				match(T__0);
				setState(52);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1792L) != 0)) {
					{
					{
					setState(49);
					dec();
					}
					}
					setState(54);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(64);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,7,_ctx) ) {
				case 1:
					{
					setState(55);
					exp(0);
					}
					break;
				case 2:
					{
					setState(57); 
					_errHandler.sync(this);
					_alt = 1;
					do {
						switch (_alt) {
						case 1:
							{
							{
							setState(56);
							stm();
							}
							}
							break;
						default:
							throw new NoViableAltException(this);
						}
						setState(59); 
						_errHandler.sync(this);
						_alt = getInterpreter().adaptivePredict(_input,5,_ctx);
					} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
					setState(62);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2013382688L) != 0)) {
						{
						setState(61);
						exp(0);
						}
					}

					}
					break;
				}
				setState(66);
				match(T__1);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParamContext extends ParserRuleContext {
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode ID() { return getToken(ImpLanParser.ID, 0); }
		public ParamContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_param; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ImpLanVisitor ) return ((ImpLanVisitor<? extends T>)visitor).visitParam(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParamContext param() throws RecognitionException {
		ParamContext _localctx = new ParamContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_param);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(70);
			type();
			setState(71);
			match(ID);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TypeContext extends ParserRuleContext {
		public TypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ImpLanVisitor ) return ((ImpLanVisitor<? extends T>)visitor).visitType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypeContext type() throws RecognitionException {
		TypeContext _localctx = new TypeContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_type);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(73);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 1792L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StmContext extends ParserRuleContext {
		public StmContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_stm; }
	 
		public StmContext() { }
		public void copyFrom(StmContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StmWhileContext extends StmContext {
		public ExpContext exp() {
			return getRuleContext(ExpContext.class,0);
		}
		public StmContext stm() {
			return getRuleContext(StmContext.class,0);
		}
		public StmWhileContext(StmContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ImpLanVisitor ) return ((ImpLanVisitor<? extends T>)visitor).visitStmWhile(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StmIFContext extends StmContext {
		public ExpContext exp() {
			return getRuleContext(ExpContext.class,0);
		}
		public StmContext stm() {
			return getRuleContext(StmContext.class,0);
		}
		public StmIFContext(StmContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ImpLanVisitor ) return ((ImpLanVisitor<? extends T>)visitor).visitStmIF(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StmFunCallContext extends StmContext {
		public TerminalNode ID() { return getToken(ImpLanParser.ID, 0); }
		public List<ExpContext> exp() {
			return getRuleContexts(ExpContext.class);
		}
		public ExpContext exp(int i) {
			return getRuleContext(ExpContext.class,i);
		}
		public StmFunCallContext(StmContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ImpLanVisitor ) return ((ImpLanVisitor<? extends T>)visitor).visitStmFunCall(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StmAssignContext extends StmContext {
		public TerminalNode ID() { return getToken(ImpLanParser.ID, 0); }
		public ExpContext exp() {
			return getRuleContext(ExpContext.class,0);
		}
		public StmAssignContext(StmContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ImpLanVisitor ) return ((ImpLanVisitor<? extends T>)visitor).visitStmAssign(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StmBlockContext extends StmContext {
		public List<DecContext> dec() {
			return getRuleContexts(DecContext.class);
		}
		public DecContext dec(int i) {
			return getRuleContext(DecContext.class,i);
		}
		public List<StmContext> stm() {
			return getRuleContexts(StmContext.class);
		}
		public StmContext stm(int i) {
			return getRuleContext(StmContext.class,i);
		}
		public StmBlockContext(StmContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ImpLanVisitor ) return ((ImpLanVisitor<? extends T>)visitor).visitStmBlock(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StmIfElseContext extends StmContext {
		public ExpContext exp() {
			return getRuleContext(ExpContext.class,0);
		}
		public List<StmContext> stm() {
			return getRuleContexts(StmContext.class);
		}
		public StmContext stm(int i) {
			return getRuleContext(StmContext.class,i);
		}
		public StmIfElseContext(StmContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ImpLanVisitor ) return ((ImpLanVisitor<? extends T>)visitor).visitStmIfElse(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StmContext stm() throws RecognitionException {
		StmContext _localctx = new StmContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_stm);
		int _la;
		try {
			setState(128);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,13,_ctx) ) {
			case 1:
				_localctx = new StmAssignContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(75);
				match(ID);
				setState(76);
				match(T__2);
				setState(77);
				exp(0);
				setState(78);
				match(T__3);
				}
				break;
			case 2:
				_localctx = new StmFunCallContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(80);
				match(ID);
				setState(81);
				match(T__4);
				setState(90);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2013382688L) != 0)) {
					{
					setState(82);
					exp(0);
					setState(87);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==T__5) {
						{
						{
						setState(83);
						match(T__5);
						setState(84);
						exp(0);
						}
						}
						setState(89);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					}
				}

				setState(92);
				match(T__6);
				setState(93);
				match(T__3);
				}
				break;
			case 3:
				_localctx = new StmIfElseContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(94);
				match(T__10);
				setState(95);
				match(T__4);
				setState(96);
				exp(0);
				setState(97);
				match(T__6);
				setState(98);
				stm();
				setState(99);
				match(T__11);
				setState(100);
				stm();
				}
				break;
			case 4:
				_localctx = new StmIFContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(102);
				match(T__10);
				setState(103);
				match(T__4);
				setState(104);
				exp(0);
				setState(105);
				match(T__6);
				setState(106);
				stm();
				}
				break;
			case 5:
				_localctx = new StmWhileContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(108);
				match(T__12);
				setState(109);
				match(T__4);
				setState(110);
				exp(0);
				setState(111);
				match(T__6);
				setState(112);
				stm();
				}
				break;
			case 6:
				_localctx = new StmBlockContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(114);
				match(T__0);
				setState(118);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1792L) != 0)) {
					{
					{
					setState(115);
					dec();
					}
					}
					setState(120);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(122); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(121);
					stm();
					}
					}
					setState(124); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 1073752066L) != 0) );
				setState(126);
				match(T__1);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpContext extends ParserRuleContext {
		public ExpContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_exp; }
	 
		public ExpContext() { }
		public void copyFrom(ExpContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpSingleContext extends ExpContext {
		public Token minus;
		public Token plus;
		public Token not;
		public ExpContext exp() {
			return getRuleContext(ExpContext.class,0);
		}
		public ExpSingleContext(ExpContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ImpLanVisitor ) return ((ImpLanVisitor<? extends T>)visitor).visitExpSingle(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpNumContext extends ExpContext {
		public TerminalNode NUM() { return getToken(ImpLanParser.NUM, 0); }
		public ExpNumContext(ExpContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ImpLanVisitor ) return ((ImpLanVisitor<? extends T>)visitor).visitExpNum(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpIfElseContext extends ExpContext {
		public ExpContext guard;
		public ExpContext thenExp;
		public Token thenBlock;
		public ExpContext elseExp;
		public Token elseBlock;
		public List<ExpContext> exp() {
			return getRuleContexts(ExpContext.class);
		}
		public ExpContext exp(int i) {
			return getRuleContext(ExpContext.class,i);
		}
		public List<DecContext> dec() {
			return getRuleContexts(DecContext.class);
		}
		public DecContext dec(int i) {
			return getRuleContext(DecContext.class,i);
		}
		public List<StmContext> stm() {
			return getRuleContexts(StmContext.class);
		}
		public StmContext stm(int i) {
			return getRuleContext(StmContext.class,i);
		}
		public ExpIfElseContext(ExpContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ImpLanVisitor ) return ((ImpLanVisitor<? extends T>)visitor).visitExpIfElse(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpTrueContext extends ExpContext {
		public ExpTrueContext(ExpContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ImpLanVisitor ) return ((ImpLanVisitor<? extends T>)visitor).visitExpTrue(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpSumContext extends ExpContext {
		public ExpContext left;
		public Token plus;
		public Token minus;
		public ExpContext right;
		public List<ExpContext> exp() {
			return getRuleContexts(ExpContext.class);
		}
		public ExpContext exp(int i) {
			return getRuleContext(ExpContext.class,i);
		}
		public ExpSumContext(ExpContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ImpLanVisitor ) return ((ImpLanVisitor<? extends T>)visitor).visitExpSum(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpOrContext extends ExpContext {
		public ExpContext left;
		public ExpContext right;
		public List<ExpContext> exp() {
			return getRuleContexts(ExpContext.class);
		}
		public ExpContext exp(int i) {
			return getRuleContext(ExpContext.class,i);
		}
		public ExpOrContext(ExpContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ImpLanVisitor ) return ((ImpLanVisitor<? extends T>)visitor).visitExpOr(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpCompContext extends ExpContext {
		public ExpContext left;
		public Token g;
		public Token l;
		public Token ge;
		public Token le;
		public ExpContext right;
		public List<ExpContext> exp() {
			return getRuleContexts(ExpContext.class);
		}
		public ExpContext exp(int i) {
			return getRuleContext(ExpContext.class,i);
		}
		public ExpCompContext(ExpContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ImpLanVisitor ) return ((ImpLanVisitor<? extends T>)visitor).visitExpComp(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpParContext extends ExpContext {
		public ExpContext exp() {
			return getRuleContext(ExpContext.class,0);
		}
		public ExpParContext(ExpContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ImpLanVisitor ) return ((ImpLanVisitor<? extends T>)visitor).visitExpPar(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpEqContext extends ExpContext {
		public ExpContext left;
		public Token eq;
		public Token neq;
		public ExpContext right;
		public List<ExpContext> exp() {
			return getRuleContexts(ExpContext.class);
		}
		public ExpContext exp(int i) {
			return getRuleContext(ExpContext.class,i);
		}
		public ExpEqContext(ExpContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ImpLanVisitor ) return ((ImpLanVisitor<? extends T>)visitor).visitExpEq(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpFalseContext extends ExpContext {
		public ExpFalseContext(ExpContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ImpLanVisitor ) return ((ImpLanVisitor<? extends T>)visitor).visitExpFalse(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpMulContext extends ExpContext {
		public ExpContext left;
		public Token mul;
		public Token div;
		public ExpContext right;
		public List<ExpContext> exp() {
			return getRuleContexts(ExpContext.class);
		}
		public ExpContext exp(int i) {
			return getRuleContext(ExpContext.class,i);
		}
		public ExpMulContext(ExpContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ImpLanVisitor ) return ((ImpLanVisitor<? extends T>)visitor).visitExpMul(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpAndContext extends ExpContext {
		public ExpContext left;
		public ExpContext right;
		public List<ExpContext> exp() {
			return getRuleContexts(ExpContext.class);
		}
		public ExpContext exp(int i) {
			return getRuleContext(ExpContext.class,i);
		}
		public ExpAndContext(ExpContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ImpLanVisitor ) return ((ImpLanVisitor<? extends T>)visitor).visitExpAnd(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpFunCallContext extends ExpContext {
		public TerminalNode ID() { return getToken(ImpLanParser.ID, 0); }
		public List<ExpContext> exp() {
			return getRuleContexts(ExpContext.class);
		}
		public ExpContext exp(int i) {
			return getRuleContext(ExpContext.class,i);
		}
		public ExpFunCallContext(ExpContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ImpLanVisitor ) return ((ImpLanVisitor<? extends T>)visitor).visitExpFunCall(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpIdContext extends ExpContext {
		public TerminalNode ID() { return getToken(ImpLanParser.ID, 0); }
		public ExpIdContext(ExpContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ImpLanVisitor ) return ((ImpLanVisitor<? extends T>)visitor).visitExpId(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpContext exp() throws RecognitionException {
		return exp(0);
	}

	private ExpContext exp(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExpContext _localctx = new ExpContext(_ctx, _parentState);
		ExpContext _prevctx = _localctx;
		int _startState = 10;
		enterRecursionRule(_localctx, 10, RULE_exp, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(199);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,23,_ctx) ) {
			case 1:
				{
				_localctx = new ExpSingleContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;

				setState(134);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case T__13:
					{
					setState(131);
					((ExpSingleContext)_localctx).minus = match(T__13);
					}
					break;
				case T__14:
					{
					setState(132);
					((ExpSingleContext)_localctx).plus = match(T__14);
					}
					break;
				case T__15:
					{
					setState(133);
					((ExpSingleContext)_localctx).not = match(T__15);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(136);
				exp(14);
				}
				break;
			case 2:
				{
				_localctx = new ExpParContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(137);
				match(T__4);
				setState(138);
				exp(0);
				setState(139);
				match(T__6);
				}
				break;
			case 3:
				{
				_localctx = new ExpIfElseContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(141);
				match(T__10);
				setState(142);
				match(T__4);
				setState(143);
				((ExpIfElseContext)_localctx).guard = exp(0);
				setState(144);
				match(T__6);
				setState(161);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case T__4:
				case T__10:
				case T__13:
				case T__14:
				case T__15:
				case T__26:
				case T__27:
				case NUM:
				case ID:
					{
					setState(145);
					((ExpIfElseContext)_localctx).thenExp = exp(0);
					}
					break;
				case T__0:
					{
					setState(146);
					((ExpIfElseContext)_localctx).thenBlock = match(T__0);
					setState(150);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1792L) != 0)) {
						{
						{
						setState(147);
						dec();
						}
						}
						setState(152);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					setState(154); 
					_errHandler.sync(this);
					_alt = 1;
					do {
						switch (_alt) {
						case 1:
							{
							{
							setState(153);
							stm();
							}
							}
							break;
						default:
							throw new NoViableAltException(this);
						}
						setState(156); 
						_errHandler.sync(this);
						_alt = getInterpreter().adaptivePredict(_input,16,_ctx);
					} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
					setState(158);
					exp(0);
					setState(159);
					match(T__1);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(163);
				match(T__11);
				setState(180);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case T__4:
				case T__10:
				case T__13:
				case T__14:
				case T__15:
				case T__26:
				case T__27:
				case NUM:
				case ID:
					{
					setState(164);
					((ExpIfElseContext)_localctx).elseExp = exp(0);
					}
					break;
				case T__0:
					{
					setState(165);
					((ExpIfElseContext)_localctx).elseBlock = match(T__0);
					setState(169);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1792L) != 0)) {
						{
						{
						setState(166);
						dec();
						}
						}
						setState(171);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					setState(173); 
					_errHandler.sync(this);
					_alt = 1;
					do {
						switch (_alt) {
						case 1:
							{
							{
							setState(172);
							stm();
							}
							}
							break;
						default:
							throw new NoViableAltException(this);
						}
						setState(175); 
						_errHandler.sync(this);
						_alt = getInterpreter().adaptivePredict(_input,19,_ctx);
					} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
					setState(177);
					exp(0);
					setState(178);
					match(T__1);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				break;
			case 4:
				{
				_localctx = new ExpNumContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(182);
				match(NUM);
				}
				break;
			case 5:
				{
				_localctx = new ExpTrueContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(183);
				match(T__26);
				}
				break;
			case 6:
				{
				_localctx = new ExpFalseContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(184);
				match(T__27);
				}
				break;
			case 7:
				{
				_localctx = new ExpIdContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(185);
				match(ID);
				}
				break;
			case 8:
				{
				_localctx = new ExpFunCallContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(186);
				match(ID);
				setState(187);
				match(T__4);
				setState(196);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2013382688L) != 0)) {
					{
					setState(188);
					exp(0);
					setState(193);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==T__5) {
						{
						{
						setState(189);
						match(T__5);
						setState(190);
						exp(0);
						}
						}
						setState(195);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					}
				}

				setState(198);
				match(T__6);
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(235);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,29,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(233);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,28,_ctx) ) {
					case 1:
						{
						_localctx = new ExpMulContext(new ExpContext(_parentctx, _parentState));
						((ExpMulContext)_localctx).left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_exp);
						setState(201);
						if (!(precpred(_ctx, 13))) throw new FailedPredicateException(this, "precpred(_ctx, 13)");
						setState(204);
						_errHandler.sync(this);
						switch (_input.LA(1)) {
						case T__16:
							{
							setState(202);
							((ExpMulContext)_localctx).mul = match(T__16);
							}
							break;
						case T__17:
							{
							setState(203);
							((ExpMulContext)_localctx).div = match(T__17);
							}
							break;
						default:
							throw new NoViableAltException(this);
						}
						setState(206);
						((ExpMulContext)_localctx).right = exp(14);
						}
						break;
					case 2:
						{
						_localctx = new ExpSumContext(new ExpContext(_parentctx, _parentState));
						((ExpSumContext)_localctx).left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_exp);
						setState(207);
						if (!(precpred(_ctx, 12))) throw new FailedPredicateException(this, "precpred(_ctx, 12)");
						setState(210);
						_errHandler.sync(this);
						switch (_input.LA(1)) {
						case T__14:
							{
							setState(208);
							((ExpSumContext)_localctx).plus = match(T__14);
							}
							break;
						case T__13:
							{
							setState(209);
							((ExpSumContext)_localctx).minus = match(T__13);
							}
							break;
						default:
							throw new NoViableAltException(this);
						}
						setState(212);
						((ExpSumContext)_localctx).right = exp(13);
						}
						break;
					case 3:
						{
						_localctx = new ExpCompContext(new ExpContext(_parentctx, _parentState));
						((ExpCompContext)_localctx).left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_exp);
						setState(213);
						if (!(precpred(_ctx, 11))) throw new FailedPredicateException(this, "precpred(_ctx, 11)");
						setState(218);
						_errHandler.sync(this);
						switch (_input.LA(1)) {
						case T__18:
							{
							setState(214);
							((ExpCompContext)_localctx).g = match(T__18);
							}
							break;
						case T__19:
							{
							setState(215);
							((ExpCompContext)_localctx).l = match(T__19);
							}
							break;
						case T__20:
							{
							setState(216);
							((ExpCompContext)_localctx).ge = match(T__20);
							}
							break;
						case T__21:
							{
							setState(217);
							((ExpCompContext)_localctx).le = match(T__21);
							}
							break;
						default:
							throw new NoViableAltException(this);
						}
						setState(220);
						((ExpCompContext)_localctx).right = exp(12);
						}
						break;
					case 4:
						{
						_localctx = new ExpEqContext(new ExpContext(_parentctx, _parentState));
						((ExpEqContext)_localctx).left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_exp);
						setState(221);
						if (!(precpred(_ctx, 10))) throw new FailedPredicateException(this, "precpred(_ctx, 10)");
						setState(224);
						_errHandler.sync(this);
						switch (_input.LA(1)) {
						case T__22:
							{
							setState(222);
							((ExpEqContext)_localctx).eq = match(T__22);
							}
							break;
						case T__23:
							{
							setState(223);
							((ExpEqContext)_localctx).neq = match(T__23);
							}
							break;
						default:
							throw new NoViableAltException(this);
						}
						setState(226);
						((ExpEqContext)_localctx).right = exp(11);
						}
						break;
					case 5:
						{
						_localctx = new ExpAndContext(new ExpContext(_parentctx, _parentState));
						((ExpAndContext)_localctx).left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_exp);
						setState(227);
						if (!(precpred(_ctx, 9))) throw new FailedPredicateException(this, "precpred(_ctx, 9)");
						setState(228);
						match(T__24);
						setState(229);
						((ExpAndContext)_localctx).right = exp(10);
						}
						break;
					case 6:
						{
						_localctx = new ExpOrContext(new ExpContext(_parentctx, _parentState));
						((ExpOrContext)_localctx).left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_exp);
						setState(230);
						if (!(precpred(_ctx, 8))) throw new FailedPredicateException(this, "precpred(_ctx, 8)");
						setState(231);
						match(T__25);
						setState(232);
						((ExpOrContext)_localctx).right = exp(9);
						}
						break;
					}
					} 
				}
				setState(237);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,29,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 5:
			return exp_sempred((ExpContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean exp_sempred(ExpContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 13);
		case 1:
			return precpred(_ctx, 12);
		case 2:
			return precpred(_ctx, 11);
		case 3:
			return precpred(_ctx, 10);
		case 4:
			return precpred(_ctx, 9);
		case 5:
			return precpred(_ctx, 8);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001\"\u00ef\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0001\u0000\u0001\u0000\u0005\u0000\u000f\b\u0000\n"+
		"\u0000\f\u0000\u0012\t\u0000\u0001\u0000\u0005\u0000\u0015\b\u0000\n\u0000"+
		"\f\u0000\u0018\t\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0005\u0001"+
		")\b\u0001\n\u0001\f\u0001,\t\u0001\u0003\u0001.\b\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0005\u00013\b\u0001\n\u0001\f\u00016\t\u0001\u0001"+
		"\u0001\u0001\u0001\u0004\u0001:\b\u0001\u000b\u0001\f\u0001;\u0001\u0001"+
		"\u0003\u0001?\b\u0001\u0003\u0001A\b\u0001\u0001\u0001\u0001\u0001\u0003"+
		"\u0001E\b\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001"+
		"\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0005\u0004V\b"+
		"\u0004\n\u0004\f\u0004Y\t\u0004\u0003\u0004[\b\u0004\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0005\u0004u\b"+
		"\u0004\n\u0004\f\u0004x\t\u0004\u0001\u0004\u0004\u0004{\b\u0004\u000b"+
		"\u0004\f\u0004|\u0001\u0004\u0001\u0004\u0003\u0004\u0081\b\u0004\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0003\u0005\u0087\b\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0005"+
		"\u0005\u0095\b\u0005\n\u0005\f\u0005\u0098\t\u0005\u0001\u0005\u0004\u0005"+
		"\u009b\b\u0005\u000b\u0005\f\u0005\u009c\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0003\u0005\u00a2\b\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0005\u0005\u00a8\b\u0005\n\u0005\f\u0005\u00ab\t\u0005\u0001\u0005"+
		"\u0004\u0005\u00ae\b\u0005\u000b\u0005\f\u0005\u00af\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0003\u0005\u00b5\b\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0005\u0005\u00c0\b\u0005\n\u0005\f\u0005\u00c3\t\u0005\u0003\u0005"+
		"\u00c5\b\u0005\u0001\u0005\u0003\u0005\u00c8\b\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0003\u0005\u00cd\b\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0003\u0005\u00d3\b\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0003\u0005\u00db\b\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0003\u0005\u00e1\b\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0005\u0005\u00ea\b\u0005\n\u0005\f\u0005\u00ed\t\u0005\u0001\u0005"+
		"\u0000\u0001\n\u0006\u0000\u0002\u0004\u0006\b\n\u0000\u0001\u0001\u0000"+
		"\b\n\u0117\u0000\f\u0001\u0000\u0000\u0000\u0002D\u0001\u0000\u0000\u0000"+
		"\u0004F\u0001\u0000\u0000\u0000\u0006I\u0001\u0000\u0000\u0000\b\u0080"+
		"\u0001\u0000\u0000\u0000\n\u00c7\u0001\u0000\u0000\u0000\f\u0010\u0005"+
		"\u0001\u0000\u0000\r\u000f\u0003\u0002\u0001\u0000\u000e\r\u0001\u0000"+
		"\u0000\u0000\u000f\u0012\u0001\u0000\u0000\u0000\u0010\u000e\u0001\u0000"+
		"\u0000\u0000\u0010\u0011\u0001\u0000\u0000\u0000\u0011\u0016\u0001\u0000"+
		"\u0000\u0000\u0012\u0010\u0001\u0000\u0000\u0000\u0013\u0015\u0003\b\u0004"+
		"\u0000\u0014\u0013\u0001\u0000\u0000\u0000\u0015\u0018\u0001\u0000\u0000"+
		"\u0000\u0016\u0014\u0001\u0000\u0000\u0000\u0016\u0017\u0001\u0000\u0000"+
		"\u0000\u0017\u0019\u0001\u0000\u0000\u0000\u0018\u0016\u0001\u0000\u0000"+
		"\u0000\u0019\u001a\u0003\n\u0005\u0000\u001a\u001b\u0005\u0002\u0000\u0000"+
		"\u001b\u0001\u0001\u0000\u0000\u0000\u001c\u001d\u0003\u0006\u0003\u0000"+
		"\u001d\u001e\u0005\u001e\u0000\u0000\u001e\u001f\u0005\u0003\u0000\u0000"+
		"\u001f \u0003\n\u0005\u0000 !\u0005\u0004\u0000\u0000!E\u0001\u0000\u0000"+
		"\u0000\"#\u0003\u0006\u0003\u0000#$\u0005\u001e\u0000\u0000$-\u0005\u0005"+
		"\u0000\u0000%*\u0003\u0004\u0002\u0000&\'\u0005\u0006\u0000\u0000\')\u0003"+
		"\u0004\u0002\u0000(&\u0001\u0000\u0000\u0000),\u0001\u0000\u0000\u0000"+
		"*(\u0001\u0000\u0000\u0000*+\u0001\u0000\u0000\u0000+.\u0001\u0000\u0000"+
		"\u0000,*\u0001\u0000\u0000\u0000-%\u0001\u0000\u0000\u0000-.\u0001\u0000"+
		"\u0000\u0000./\u0001\u0000\u0000\u0000/0\u0005\u0007\u0000\u000004\u0005"+
		"\u0001\u0000\u000013\u0003\u0002\u0001\u000021\u0001\u0000\u0000\u0000"+
		"36\u0001\u0000\u0000\u000042\u0001\u0000\u0000\u000045\u0001\u0000\u0000"+
		"\u00005@\u0001\u0000\u0000\u000064\u0001\u0000\u0000\u00007A\u0003\n\u0005"+
		"\u00008:\u0003\b\u0004\u000098\u0001\u0000\u0000\u0000:;\u0001\u0000\u0000"+
		"\u0000;9\u0001\u0000\u0000\u0000;<\u0001\u0000\u0000\u0000<>\u0001\u0000"+
		"\u0000\u0000=?\u0003\n\u0005\u0000>=\u0001\u0000\u0000\u0000>?\u0001\u0000"+
		"\u0000\u0000?A\u0001\u0000\u0000\u0000@7\u0001\u0000\u0000\u0000@9\u0001"+
		"\u0000\u0000\u0000AB\u0001\u0000\u0000\u0000BC\u0005\u0002\u0000\u0000"+
		"CE\u0001\u0000\u0000\u0000D\u001c\u0001\u0000\u0000\u0000D\"\u0001\u0000"+
		"\u0000\u0000E\u0003\u0001\u0000\u0000\u0000FG\u0003\u0006\u0003\u0000"+
		"GH\u0005\u001e\u0000\u0000H\u0005\u0001\u0000\u0000\u0000IJ\u0007\u0000"+
		"\u0000\u0000J\u0007\u0001\u0000\u0000\u0000KL\u0005\u001e\u0000\u0000"+
		"LM\u0005\u0003\u0000\u0000MN\u0003\n\u0005\u0000NO\u0005\u0004\u0000\u0000"+
		"O\u0081\u0001\u0000\u0000\u0000PQ\u0005\u001e\u0000\u0000QZ\u0005\u0005"+
		"\u0000\u0000RW\u0003\n\u0005\u0000ST\u0005\u0006\u0000\u0000TV\u0003\n"+
		"\u0005\u0000US\u0001\u0000\u0000\u0000VY\u0001\u0000\u0000\u0000WU\u0001"+
		"\u0000\u0000\u0000WX\u0001\u0000\u0000\u0000X[\u0001\u0000\u0000\u0000"+
		"YW\u0001\u0000\u0000\u0000ZR\u0001\u0000\u0000\u0000Z[\u0001\u0000\u0000"+
		"\u0000[\\\u0001\u0000\u0000\u0000\\]\u0005\u0007\u0000\u0000]\u0081\u0005"+
		"\u0004\u0000\u0000^_\u0005\u000b\u0000\u0000_`\u0005\u0005\u0000\u0000"+
		"`a\u0003\n\u0005\u0000ab\u0005\u0007\u0000\u0000bc\u0003\b\u0004\u0000"+
		"cd\u0005\f\u0000\u0000de\u0003\b\u0004\u0000e\u0081\u0001\u0000\u0000"+
		"\u0000fg\u0005\u000b\u0000\u0000gh\u0005\u0005\u0000\u0000hi\u0003\n\u0005"+
		"\u0000ij\u0005\u0007\u0000\u0000jk\u0003\b\u0004\u0000k\u0081\u0001\u0000"+
		"\u0000\u0000lm\u0005\r\u0000\u0000mn\u0005\u0005\u0000\u0000no\u0003\n"+
		"\u0005\u0000op\u0005\u0007\u0000\u0000pq\u0003\b\u0004\u0000q\u0081\u0001"+
		"\u0000\u0000\u0000rv\u0005\u0001\u0000\u0000su\u0003\u0002\u0001\u0000"+
		"ts\u0001\u0000\u0000\u0000ux\u0001\u0000\u0000\u0000vt\u0001\u0000\u0000"+
		"\u0000vw\u0001\u0000\u0000\u0000wz\u0001\u0000\u0000\u0000xv\u0001\u0000"+
		"\u0000\u0000y{\u0003\b\u0004\u0000zy\u0001\u0000\u0000\u0000{|\u0001\u0000"+
		"\u0000\u0000|z\u0001\u0000\u0000\u0000|}\u0001\u0000\u0000\u0000}~\u0001"+
		"\u0000\u0000\u0000~\u007f\u0005\u0002\u0000\u0000\u007f\u0081\u0001\u0000"+
		"\u0000\u0000\u0080K\u0001\u0000\u0000\u0000\u0080P\u0001\u0000\u0000\u0000"+
		"\u0080^\u0001\u0000\u0000\u0000\u0080f\u0001\u0000\u0000\u0000\u0080l"+
		"\u0001\u0000\u0000\u0000\u0080r\u0001\u0000\u0000\u0000\u0081\t\u0001"+
		"\u0000\u0000\u0000\u0082\u0086\u0006\u0005\uffff\uffff\u0000\u0083\u0087"+
		"\u0005\u000e\u0000\u0000\u0084\u0087\u0005\u000f\u0000\u0000\u0085\u0087"+
		"\u0005\u0010\u0000\u0000\u0086\u0083\u0001\u0000\u0000\u0000\u0086\u0084"+
		"\u0001\u0000\u0000\u0000\u0086\u0085\u0001\u0000\u0000\u0000\u0087\u0088"+
		"\u0001\u0000\u0000\u0000\u0088\u00c8\u0003\n\u0005\u000e\u0089\u008a\u0005"+
		"\u0005\u0000\u0000\u008a\u008b\u0003\n\u0005\u0000\u008b\u008c\u0005\u0007"+
		"\u0000\u0000\u008c\u00c8\u0001\u0000\u0000\u0000\u008d\u008e\u0005\u000b"+
		"\u0000\u0000\u008e\u008f\u0005\u0005\u0000\u0000\u008f\u0090\u0003\n\u0005"+
		"\u0000\u0090\u00a1\u0005\u0007\u0000\u0000\u0091\u00a2\u0003\n\u0005\u0000"+
		"\u0092\u0096\u0005\u0001\u0000\u0000\u0093\u0095\u0003\u0002\u0001\u0000"+
		"\u0094\u0093\u0001\u0000\u0000\u0000\u0095\u0098\u0001\u0000\u0000\u0000"+
		"\u0096\u0094\u0001\u0000\u0000\u0000\u0096\u0097\u0001\u0000\u0000\u0000"+
		"\u0097\u009a\u0001\u0000\u0000\u0000\u0098\u0096\u0001\u0000\u0000\u0000"+
		"\u0099\u009b\u0003\b\u0004\u0000\u009a\u0099\u0001\u0000\u0000\u0000\u009b"+
		"\u009c\u0001\u0000\u0000\u0000\u009c\u009a\u0001\u0000\u0000\u0000\u009c"+
		"\u009d\u0001\u0000\u0000\u0000\u009d\u009e\u0001\u0000\u0000\u0000\u009e"+
		"\u009f\u0003\n\u0005\u0000\u009f\u00a0\u0005\u0002\u0000\u0000\u00a0\u00a2"+
		"\u0001\u0000\u0000\u0000\u00a1\u0091\u0001\u0000\u0000\u0000\u00a1\u0092"+
		"\u0001\u0000\u0000\u0000\u00a2\u00a3\u0001\u0000\u0000\u0000\u00a3\u00b4"+
		"\u0005\f\u0000\u0000\u00a4\u00b5\u0003\n\u0005\u0000\u00a5\u00a9\u0005"+
		"\u0001\u0000\u0000\u00a6\u00a8\u0003\u0002\u0001\u0000\u00a7\u00a6\u0001"+
		"\u0000\u0000\u0000\u00a8\u00ab\u0001\u0000\u0000\u0000\u00a9\u00a7\u0001"+
		"\u0000\u0000\u0000\u00a9\u00aa\u0001\u0000\u0000\u0000\u00aa\u00ad\u0001"+
		"\u0000\u0000\u0000\u00ab\u00a9\u0001\u0000\u0000\u0000\u00ac\u00ae\u0003"+
		"\b\u0004\u0000\u00ad\u00ac\u0001\u0000\u0000\u0000\u00ae\u00af\u0001\u0000"+
		"\u0000\u0000\u00af\u00ad\u0001\u0000\u0000\u0000\u00af\u00b0\u0001\u0000"+
		"\u0000\u0000\u00b0\u00b1\u0001\u0000\u0000\u0000\u00b1\u00b2\u0003\n\u0005"+
		"\u0000\u00b2\u00b3\u0005\u0002\u0000\u0000\u00b3\u00b5\u0001\u0000\u0000"+
		"\u0000\u00b4\u00a4\u0001\u0000\u0000\u0000\u00b4\u00a5\u0001\u0000\u0000"+
		"\u0000\u00b5\u00c8\u0001\u0000\u0000\u0000\u00b6\u00c8\u0005\u001d\u0000"+
		"\u0000\u00b7\u00c8\u0005\u001b\u0000\u0000\u00b8\u00c8\u0005\u001c\u0000"+
		"\u0000\u00b9\u00c8\u0005\u001e\u0000\u0000\u00ba\u00bb\u0005\u001e\u0000"+
		"\u0000\u00bb\u00c4\u0005\u0005\u0000\u0000\u00bc\u00c1\u0003\n\u0005\u0000"+
		"\u00bd\u00be\u0005\u0006\u0000\u0000\u00be\u00c0\u0003\n\u0005\u0000\u00bf"+
		"\u00bd\u0001\u0000\u0000\u0000\u00c0\u00c3\u0001\u0000\u0000\u0000\u00c1"+
		"\u00bf\u0001\u0000\u0000\u0000\u00c1\u00c2\u0001\u0000\u0000\u0000\u00c2"+
		"\u00c5\u0001\u0000\u0000\u0000\u00c3\u00c1\u0001\u0000\u0000\u0000\u00c4"+
		"\u00bc\u0001\u0000\u0000\u0000\u00c4\u00c5\u0001\u0000\u0000\u0000\u00c5"+
		"\u00c6\u0001\u0000\u0000\u0000\u00c6\u00c8\u0005\u0007\u0000\u0000\u00c7"+
		"\u0082\u0001\u0000\u0000\u0000\u00c7\u0089\u0001\u0000\u0000\u0000\u00c7"+
		"\u008d\u0001\u0000\u0000\u0000\u00c7\u00b6\u0001\u0000\u0000\u0000\u00c7"+
		"\u00b7\u0001\u0000\u0000\u0000\u00c7\u00b8\u0001\u0000\u0000\u0000\u00c7"+
		"\u00b9\u0001\u0000\u0000\u0000\u00c7\u00ba\u0001\u0000\u0000\u0000\u00c8"+
		"\u00eb\u0001\u0000\u0000\u0000\u00c9\u00cc\n\r\u0000\u0000\u00ca\u00cd"+
		"\u0005\u0011\u0000\u0000\u00cb\u00cd\u0005\u0012\u0000\u0000\u00cc\u00ca"+
		"\u0001\u0000\u0000\u0000\u00cc\u00cb\u0001\u0000\u0000\u0000\u00cd\u00ce"+
		"\u0001\u0000\u0000\u0000\u00ce\u00ea\u0003\n\u0005\u000e\u00cf\u00d2\n"+
		"\f\u0000\u0000\u00d0\u00d3\u0005\u000f\u0000\u0000\u00d1\u00d3\u0005\u000e"+
		"\u0000\u0000\u00d2\u00d0\u0001\u0000\u0000\u0000\u00d2\u00d1\u0001\u0000"+
		"\u0000\u0000\u00d3\u00d4\u0001\u0000\u0000\u0000\u00d4\u00ea\u0003\n\u0005"+
		"\r\u00d5\u00da\n\u000b\u0000\u0000\u00d6\u00db\u0005\u0013\u0000\u0000"+
		"\u00d7\u00db\u0005\u0014\u0000\u0000\u00d8\u00db\u0005\u0015\u0000\u0000"+
		"\u00d9\u00db\u0005\u0016\u0000\u0000\u00da\u00d6\u0001\u0000\u0000\u0000"+
		"\u00da\u00d7\u0001\u0000\u0000\u0000\u00da\u00d8\u0001\u0000\u0000\u0000"+
		"\u00da\u00d9\u0001\u0000\u0000\u0000\u00db\u00dc\u0001\u0000\u0000\u0000"+
		"\u00dc\u00ea\u0003\n\u0005\f\u00dd\u00e0\n\n\u0000\u0000\u00de\u00e1\u0005"+
		"\u0017\u0000\u0000\u00df\u00e1\u0005\u0018\u0000\u0000\u00e0\u00de\u0001"+
		"\u0000\u0000\u0000\u00e0\u00df\u0001\u0000\u0000\u0000\u00e1\u00e2\u0001"+
		"\u0000\u0000\u0000\u00e2\u00ea\u0003\n\u0005\u000b\u00e3\u00e4\n\t\u0000"+
		"\u0000\u00e4\u00e5\u0005\u0019\u0000\u0000\u00e5\u00ea\u0003\n\u0005\n"+
		"\u00e6\u00e7\n\b\u0000\u0000\u00e7\u00e8\u0005\u001a\u0000\u0000\u00e8"+
		"\u00ea\u0003\n\u0005\t\u00e9\u00c9\u0001\u0000\u0000\u0000\u00e9\u00cf"+
		"\u0001\u0000\u0000\u0000\u00e9\u00d5\u0001\u0000\u0000\u0000\u00e9\u00dd"+
		"\u0001\u0000\u0000\u0000\u00e9\u00e3\u0001\u0000\u0000\u0000\u00e9\u00e6"+
		"\u0001\u0000\u0000\u0000\u00ea\u00ed\u0001\u0000\u0000\u0000\u00eb\u00e9"+
		"\u0001\u0000\u0000\u0000\u00eb\u00ec\u0001\u0000\u0000\u0000\u00ec\u000b"+
		"\u0001\u0000\u0000\u0000\u00ed\u00eb\u0001\u0000\u0000\u0000\u001e\u0010"+
		"\u0016*-4;>@DWZv|\u0080\u0086\u0096\u009c\u00a1\u00a9\u00af\u00b4\u00c1"+
		"\u00c4\u00c7\u00cc\u00d2\u00da\u00e0\u00e9\u00eb";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}