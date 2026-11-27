package com.sp.exp;

public record SubExpr(Expr lhs, Expr rhs) implements Expr {
}
