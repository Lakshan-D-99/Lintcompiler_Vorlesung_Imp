package com.sp.parser.ast;

import com.sp.exp.AddExpr;
import com.sp.exp.Expr;
import com.sp.exp.IntLit;
import com.sp.exp.SubExpr;

public class InterpreterLInt {

    public Expr evaluate(Expr expr){

        return switch (expr){

            case IntLit(int value) -> new IntLit(value);

            case AddExpr(Expr lhs, Expr rhs) -> {
                int a = asInt(evaluate(lhs));
                int b = asInt(evaluate(rhs));
                yield new IntLit(a+b);
            }

            case SubExpr(Expr lhs, Expr rhs) -> {
                int a = asInt(evaluate(lhs));
                int b = asInt(evaluate(rhs));
                yield new IntLit(a-b);
            }

            default -> throw new IllegalStateException("Unexpected value: " + expr);
        };
    }

    protected int asInt(Expr v) {
        if (v instanceof IntLit(var val)) return val;
        throw new RuntimeException("number expected");
    }
}
