package com.sp;

public class Main {

    static void main() {

       /* // Define the AST for an Addition
        Expr astAdd = new AddExpr(
                new AddExpr(
                        new IntLit(5),
                        new IntLit(10)),
                new AddExpr(
                        new IntLit(3),
                        new IntLit(15)
                )
        );

        // Define the AST for a Subtraction
        Expr astSub = new SubExpr(new IntLit(20), new IntLit(10));

        // Build the Interpreter to interpret the AST
        InterpreterLInt interpreterLInt = new InterpreterLInt();

        // Print out the both Add and Sub
        IO.println(interpreterLInt.evaluate(astAdd));
        IO.println(interpreterLInt.evaluate(astSub));*/

        String source = "( + (* 4 2 ) (* 1 3 ) )";




    }
}
