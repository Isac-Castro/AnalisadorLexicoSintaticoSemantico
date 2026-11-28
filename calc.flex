import java_cup.runtime.*;

%%

%class scanner
%unicode
%cup
%line
%column

%state COMMENT

%{
    private Symbol symbol(int type) {
        return new Symbol(type, yyline + 1, yycolumn + 1);
    }

    private Symbol symbol(int type, Object value) {
        return new Symbol(type, yyline + 1, yycolumn + 1, value);
    }
%}

WHITESPACE = [ \t\f\r\n]+
DIGIT = [0-9]+
ID = [a-zA-Z_][a-zA-Z0-9_]*

%%

<YYINITIAL> {

    /* Espaços */
    {WHITESPACE}  { /* Ignorar */ }

    /* Comentários */
    "//"[^\r\n]*  { /* Ignorar comentário */ }

    "/*"          { yybegin(COMMENT); }

    /* Palavras reservadas */
    "int"         { return symbol(sym.INT); }
    "bool"        { return symbol(sym.BOOL); }
    "if"          { return symbol(sym.IF); }
    "else"        { return symbol(sym.ELSE); }
    "while"       { return symbol(sym.WHILE); }
    "print"       { return symbol(sym.PRINT); }
    "true"        { return symbol(sym.TRUE); }
    "false"       { return symbol(sym.FALSE); }

    /* Operadores aritméticos */
    "+"           { return symbol(sym.PLUS); }
    "-"           { return symbol(sym.MINUS); }
    "*"           { return symbol(sym.TIMES); }
    "/"           { return symbol(sym.DIVIDE); }

    /* Operadores relacionais */
    "=="          { return symbol(sym.EQUAL); }
    "!="          { return symbol(sym.NOT_EQUAL); }
    ">="          { return symbol(sym.GREATER_EQUAL); }
    "<="          { return symbol(sym.LESS_EQUAL); }
    ">"           { return symbol(sym.GREATER); }
    "<"           { return symbol(sym.LESS); }

    /* Operadores lógicos */
    "&&"          { return symbol(sym.AND); }
    "||"          { return symbol(sym.OR); }
    "!"           { return symbol(sym.NOT); }

    /* Atribuição */
    "="           { return symbol(sym.ASSIGN); }

    /* Delimitadores */
    ";"           { return symbol(sym.SEMI); }
    "("           { return symbol(sym.LPAREN); }
    ")"           { return symbol(sym.RPAREN); }
    "{"           { return symbol(sym.LBRACE); }
    "}"           { return symbol(sym.RBRACE); }

    /* Números */
    {DIGIT}       {
                      return symbol(sym.NUMBER,
                          Integer.valueOf(yytext()));
                  }

    /* Identificadores */
    {ID}          {
                      return symbol(sym.ID, yytext());
                  }

    /* Caracteres inválidos */
    .             {
                      System.err.println(
                          "Erro lexico: caractere invalido '" +
                          yytext() + "' na linha " +
                          (yyline + 1) + ", coluna " +
                          (yycolumn + 1)
                      );
                  }
}

/* Estado de comentários */
<COMMENT> {
    "*/"          { yybegin(YYINITIAL); }
    [^*]+         { /* Ignorar */ }
    "*"           { /* Ignorar */ }
    <<EOF>>       {
                      System.err.println(
                          "Erro lexico: comentario nao finalizado."
                      );
                      return symbol(sym.EOF);
                  }
}
