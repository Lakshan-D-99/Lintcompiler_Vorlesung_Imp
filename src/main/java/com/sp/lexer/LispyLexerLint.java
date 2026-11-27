package com.sp.lexer;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class LispyLexerLint {

    protected String source;
    protected int current;

    public List<Token> scan(String input){
        this.source = input;
        this.current = 0;
        List<Token> tokens = new ArrayList<>();

        do tokens.add(nextToken());
        while (tokens.getLast().tokenKind() != TokenKind.EOF);

        return tokens;
    }

    protected Token nextToken() {
        skipIrrelevant();

        if (!isAtEnd()) {
            char c = advance();

            if (Character.isDigit(c)) {
                String lexeme = c + readWhile(Character::isDigit);
                return new Token(TokenKind.INT,lexeme);
            }
            return switch (c) {
                case '(' -> new Token(TokenKind.LPAREN,"(");
                case ')' -> new Token(TokenKind.RPAREN,")");
                case '+' -> new Token(TokenKind.PLUS,"+");
                case '-' -> new Token(TokenKind.MINUS,"-");
                case '*' -> new Token(TokenKind.STAR,"*");
                case '/' -> new Token(TokenKind.DIVIDE,"/");
                default -> throw new RuntimeException("unexpected character");
            };
        }
        return new Token(TokenKind.EOF,"<EOF>");
    }

    protected boolean isAtEnd() { return current >= source.length(); }

    protected char peek() { return peek(0); }
    protected char peek(int la) {
        if (la < 0 || current + la >= source.length()) return '\0';
        return source.charAt(current + la);
    }

    protected char advance() { return isAtEnd() ? '\0' : source.charAt(current++); }

    protected void skipIrrelevant() {
        while (!isAtEnd()){
            switch (peek()){
                case ' ','\t','\n','\r' -> readWhile(Character::isWhitespace);
                case ';' ->{
                    if (peek(1)==';') readWhile(character -> character != '\n' && character != '\r');
                    else return;
                }
                default -> {
                    return;
                }
            }
        }
    }

    protected String readWhile(Predicate<Character> pred) {
        StringBuilder sb = new StringBuilder();
        while (!isAtEnd() && pred.test(peek())) sb.append(advance());
        return sb.toString();
    }
}
