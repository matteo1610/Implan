grammar ImpLan;

/*------------------------------------------------------------------
 * PARSER RULES
 *------------------------------------------------------------------*/

prog   : '{' dec* stm* exp '}'
       ;

dec    : type ID '=' exp ';'
        | type ID '(' ( param ( ',' param)* )? ')' '{' dec* (exp | stm+ exp?) '}'
       ;

param  : type ID ;

type   : 'int'
        | 'bool'
        | 'void'
       ;

stm    : ID '=' exp ';'
        | ID '(' (exp (',' exp)* )? ')' ';'
        | 'if' '(' exp ')' stm 'else' stm
        | 'if' '(' exp ')' stm
        | 'while' '(' exp ')' stm
        | '{' dec* stm+ '}'
       ;

exp    :  ('-' | '+' | '!') exp
        | exp ('*' | '/') exp
        | exp ('+' | '-') exp
        | exp ('>' | '<' | '>=' | '<=') exp
        | exp ('==' | '!=') exp
        | exp '&&' exp
        | exp '||' exp
        | '(' exp ')'
        | 'if' '(' exp ')' (exp | '{' dec* stm+ exp '}') 'else' (exp | '{' dec* stm+ exp '}')
        | NUM | 'true' | 'false' | ID | ID '(' (exp (',' exp)* )? ')'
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
