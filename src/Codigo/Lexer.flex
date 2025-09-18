package Codigo;
import static Codigo.Tokens.*;
%%
%class Lexer
%type Tokens
L=[a-zA-Z_]+
D=[0-9]+
espacio=[ ,\t,\r,\n]+
%{
    public String lexeme;
%}
%%
int |
if |
else |
float |
char |
main |
While {lexeme=yytext(); return Reservadas;}

{espacio} {/*Ignore*/}
"//".* {/*Ignore*/}
"=" {return Igual;}
"+" {return Suma;}
"-" {return Resta;}
"*" {return Multiplicacion;}
"/" {return Division;}

";" {lexeme=yytext(); return OperadorLog;}
"(" {lexeme=yytext(); return OperadorLog;}
")" {lexeme=yytext(); return OperadorLog;}
"{" {lexeme=yytext(); return OperadorLog;}
"}" {lexeme=yytext(); return OperadorLog;}
"'" {lexeme=yytext(); return OperadorLog;}

[0-9]{8} {lexeme=yytext(); return NumeroControl;}
[0-9]{10} {lexeme=yytext(); return NumeroTelefono;}

{L}({L}|{D})* {lexeme=yytext(); return Identificador;}
("(-"{D}+")")|{D}+ {lexeme=yytext(); return Numero;}
. {return ERROR;}

/*
faltan (.) y (<)

main()
{
int a,b,c=7;
float r=2.3;
char z='h';
for(a<b)
}

usar regex para numeero de cotrol

analizar: ejemplo numero control analizar 22070024

(22) año que entramos
(07) mes
(0) numeero deel tec
(024) numeero aleatorio

*/