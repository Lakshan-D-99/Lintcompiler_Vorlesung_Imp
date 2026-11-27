package com.sp.parser;

import com.sp.exp.*;
import com.sp.lexer.Token;
import com.sp.lexer.TokenKind;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RdParserLispy {
    private List<Token> tokens; // This List is used to store all the Tokens
    private int current;    // For current token

    public Expr parserLint(List<Token> input){
        tokens = input;
        current = 0;

        Expr expr = parseEform();
        match(TokenKind.EOF);

        return expr;
    }

    private Expr parseEform(){
        if (check(TokenKind.INT)){
            return parseAtom();
        }

        if (check(TokenKind.LPAREN)){
            if (peek(1).tokenKind() == TokenKind.PLUS) return parseAdd();
            if (peek(1).tokenKind() == TokenKind.MINUS) return parseSub();
            if (peek(1).tokenKind() == TokenKind.STAR) return parseMulti();
            if (peek(1).tokenKind() == TokenKind.DIVIDE) return parseDivide();
        }

        throw new RuntimeException("Unexpected Token: " + peek());

    }

    // Now we can define the Rules to parse the Expressions
    // To parse Numbers, we call them as Atoms and parse them
    private Expr parseAtom(){
        Token token = match(TokenKind.INT);
        return new IntLit(Integer.parseInt(token.lexeme()));
    }

    // Expression to Add two or many numbers
    private Expr parseAdd(){
        match(TokenKind.LPAREN);
        match(TokenKind.PLUS);

        List<Expr> ops = new ArrayList<>();
        ops.add(parseEform() );
        ops.add(parseEform() );

        while (!check(TokenKind.RPAREN)) ops.add(parseEform());

        advance();

        return ops.stream().reduce(AddExpr::new).orElseThrow();
    }

    // Expression to subtract two or many numbers
    private Expr parseSub(){
        match(TokenKind.LPAREN);
        match(TokenKind.MINUS);

        List<Expr> ops = new ArrayList<>();
        ops.add(parseEform());
        ops.add(parseEform());
        while (!check(TokenKind.RPAREN)) ops.add(parseEform());

        advance();

        return ops.stream().reduce(SubExpr::new).orElseThrow();
    }

    // Expression to Multiply two or many numbers
    private Expr parseMulti(){
        match(TokenKind.LPAREN);
        match(TokenKind.STAR);

        List<Expr> ops = new ArrayList<>();
        ops.add(parseEform());
        ops.add(parseEform());
        while (!check(TokenKind.RPAREN)) ops.add(parseEform());

        advance();

        return ops.stream().reduce(MulExpr::new).orElseThrow();
    }

    // Expression to Divide two or many numbers
    private Expr parseDivide(){
        match(TokenKind.LPAREN);
        match(TokenKind.DIVIDE);

        List<Expr> ops = new ArrayList<>();
        ops.add(parseEform());
        ops.add(parseEform());
        while (!check(TokenKind.RPAREN)) ops.add(parseEform());

        advance();

        return ops.stream().reduce(DivExpr::new).orElseThrow();
    }

    protected boolean isAtEnd() {
        return peek().tokenKind() == TokenKind.EOF;
    }

    protected Token peek() {
        return peek(0);
    }

    protected Token peek(int la) {
        if (la < 0 || current + la >= tokens.size()) return tokens.getLast();  // EOF
        return tokens.get(current + la);
    }

    protected Token advance() {
        return isAtEnd() ? tokens.getLast() : tokens.get(current++);
    }

    protected boolean check(TokenKind... expected) {
        return Arrays.stream(expected).anyMatch(e -> e == peek().tokenKind());
    }

    protected Token match(TokenKind... expected) {
        if (check(expected)) return advance();
        throw new RuntimeException("unexpected token: " + peek());
    }
}
