package org.ioopm.calculator.ast;

import org.ioopm.calculator.visitor.*;

public class Cos extends Unary {
    public Cos(SymbolicExpression primary) {
        super(primary, "Cos");
    }

    public @Override String getName() {
        return "cos";
    }

    public @Override SymbolicExpression accept(Visitor v) {  
        return v.visit(this);
    }
}
