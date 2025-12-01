package org.ioopm.calculator.ast;

import org.ioopm.calculator.visitor.*;

public class Multiplication extends Binary {
    public Multiplication(SymbolicExpression lhs, SymbolicExpression rhs) {
        super(lhs, rhs, "Multiplication");
    }

    public @Override String getName() {
        return "*";
    }

    public @Override SymbolicExpression accept(Visitor v) {  
        return v.visit(this);
    }
}
