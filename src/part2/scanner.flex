package part2;

import java_cup.runtime.*;

%%
/* ----------------- Options and Declarations Section----------------- */

%class Scanner

%line
%column

%cup
%unicode

/*
  Declarations
*/

%{
    private Symbol symbol(int type) {
       return new Symbol(type, yyline, yycolumn);
    }
    private Symbol symbol(int type, Object value) {
        return new Symbol(type, yyline, yycolumn, value);
    }
%}


/*
  Macro Declarations
*/

LineTerminator = \r|\n|\r\n

WhiteSpace     = {LineTerminator} | [ \t\f]

Identifier     = [a-zA-Z_][a-zA-Z0-9_]*

StringLiteral  = \"([^\\\"]|\\.)*\"   /* from stack overflow */




%%
/* ------------------------Lexical Rules Section---------------------- */

<YYINITIAL> {
 "if"     { return symbol(sym.IF); }
 "else"   { return symbol(sym.ELSE); }
 "prefix" { return symbol(sym.PREFIX); }
 "suffix" { return symbol(sym.SUFFIX); }
 "+"      { return symbol(sym.PLUS); }
 "("      { return symbol(sym.LPAREN); }
 ")"      { return symbol(sym.RPAREN); }
 "{"      { return symbol(sym.LBRACE); }
 "}"      { return symbol(sym.RBRACE); }
 ","      { return symbol(sym.COMMA); }
}


{StringLiteral} { return symbol(sym.STRING_LITERAL, yytext()); }

{Identifier} { return symbol(sym.IDENTIFIER, yytext()); }

{WhiteSpace} { /* do nothing */ }

[^]                    { throw new Error("Illegal character <"+yytext()+">"); }
