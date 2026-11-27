package com.sp.parser.ast;

import com.sp.exp.DivExpr;
import com.sp.exp.Expr;
import com.sp.exp.IntLit;
import com.sp.exp.MulExpr;

public class InterpreterLexpr extends InterpreterLInt {

    @Override
    public Expr evaluate(Expr expr) {
        return switch (expr){

            case MulExpr(var left,var right)->{
                int a = asInt(evaluate(left));
                int b = asInt(evaluate(right));
                yield new IntLit(a*b);
            }

            case DivExpr(var left,var rhs)->{
                int a = asInt(evaluate(left));
                int b = asInt(evaluate(rhs));
                yield new IntLit(a/b);
            }

            default -> super.evaluate(expr);
        };
    }
}
