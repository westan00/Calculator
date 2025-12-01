package org.ioopm.calculator.ast;

import org.ioopm.calculator.visitor.*;

public class Subtraction extends Binary {
    public Subtraction(SymbolicExpression lhs, SymbolicExpression rhs) {
        super(lhs, rhs, "Subtraction");
    }

    public @Override String getName() {
        return "-";
    }

    public @Override int getPriority() {
        return 50;
    }

    public @Override SymbolicExpression accept(Visitor v) {  
        return v.visit(this);
    }
}
