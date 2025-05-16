grammar ImpLan;

/*------------------------------------------------------------------
 * PARSER RULES
 *------------------------------------------------------------------*/

prog   : '{' dec* stm* exp '}'
       ;

dec    : type ID '=' exp ';'                                                                                    #varDec
       | type ID '(' ( param ( ',' param)* )? ')' '{' decs+=dec* (singleExp= exp | stms+=stm+ retExp=exp?) '}'  #funDec
       ;

param  : type ID ;

type   : 'int'
       | 'bool'
       | 'void'
       ;

stm    : ID '=' exp ';'                        #stmAssign
       | ID '(' (exp (',' exp)* )? ')' ';'     #stmFunCall
       | 'if' '(' exp ')' stm 'else' stm       #stmIfElse
       | 'if' '(' exp ')' stm                  #stmIF
       | 'while' '(' exp ')' stm               #stmWhile
       | '{' dec* stm+ '}'                     #stmBlock
       ;

exp    : op=('-' | '+' | '!') exp                                                                      #expSingle
       | left=exp op=('*' | '/') right=exp                                                             #expMul
       | left=exp op=('+' | '-') right=exp                                                             #expSum
       | left=exp op=('>' | '<' | '>=' | '<=') right=exp                                               #expComp
       | left=exp op=( '==' | '!=') right=exp                                                          #expEq
       | left=exp op='&&' right=exp                                                                    #expAnd
       | left=exp op='||' right=exp                                                                    #expOr
       | '(' exp ')'                                                                                   #expPar
       | 'if' '(' guard=exp ')' (thenExp=exp | '{' thenDecs+=dec* thenStms+=stm+ thenRet=exp '}')
         'else' (elseExp=exp | '{' elseDecs+=dec* elseStms+=stm+ elseRet=exp '}')                      #expIfElse
       | NUM                                                                                           #expNum
       | 'true'                                                                                        #expTrue
       | 'false'                                                                                       #expFalse
       | ID                                                                                            #expId
       | ID '(' (exp (',' exp)* )? ')'                                                                 #expFunCall
       ;

/*------------------------------------------------------------------
 * LEXER RULES
 *------------------------------------------------------------------*/

//Numbers
fragment DIGIT  : [0-9] ;
NUM       : '0' | [1-9] DIGIT* ;

//IDs
fragment CHAR  : [a-zA-Z] ;
ID              : CHAR (CHAR | DIGIT)* ;

//ESCAPE SEQUENCES
WS              : (' '|'\t'|'\n'|'\r')-> skip;
LINECOMENTS    : '//' (~('\n'|'\r'))* -> skip;
BLOCKCOMENTS    : '/*'( ~('/'|'*')|'/'~'*'|'*'~'/'|BLOCKCOMENTS)* '*/' -> skip;

 //VERY SIMPLISTIC ERROR CHECK FOR THE LEXING PROCESS, THE OUTPUT GOES DIRECTLY TO THE TERMINAL
 //THIS IS WRONG!!!!
ERR     : .  ;
