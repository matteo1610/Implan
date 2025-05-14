grammar ImpLan;

/*------------------------------------------------------------------
 * PARSER RULES
 *------------------------------------------------------------------*/

//
prog   : '{' dec* stm* exp '}'
       ;

dec    : type ID '=' exp ';'    #varDec
        | type ID '(' ( param ( ',' param)* )? ')' '{' dec* (exp | stm+ exp?) '}'   #funDec
       ;

param  : type ID ;

type   : 'int'
        | 'bool'
        | 'void'
       ;

stm     : ID '=' exp ';'                        #stmAssign
        | ID '(' (exp (',' exp)* )? ')' ';'     #stmFunCall
        | 'if' '(' exp ')' stm 'else' stm       #stmIfElse
        | 'if' '(' exp ')' stm                  #stmIF
        | 'while' '(' exp ')' stm               #stmWhile
        | '{' dec* stm+ '}'                     #stmBlock
       ;

exp    :  (minus='-' | plus='+' | not='!') exp                                  #expSingle
        | left=exp (mul='*' | div='/') right=exp                                #expMul
        | left=exp (plus='+' | minus='-') right=exp                             #expSum
        | left=exp (g='>' | l='<' | ge='>=' | le='<=') right=exp                #expComp
        | left=exp (eq='==' | neq='!=') right=exp                               #expEq
        | left=exp '&&' right=exp                                               #expAnd
        | left=exp '||' right=exp                                               #expOr
        | '(' exp ')'                                                           #expPar
        | 'if' '(' guard=exp ')' (thenExp=exp | thenBlock='{' dec* stm+ exp '}')
            'else' (elseExp=exp | elseBlock='{' dec* stm+ exp '}')              #expIfElse
        | NUM #expNum| 'true' #expTrue| 'false' #expFalse
        | ID  #expId| ID '(' (exp (',' exp)* )? ')'                             #expFunCall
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
