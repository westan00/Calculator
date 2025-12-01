package org.ioopm.calculator.ast;

import org.ioopm.calculator.visitor.*;

public class Negation extends Unary {
    public Negation(SymbolicExpression primary) {
        super(primary, "Negation");
    }

    public @Override String getName() {
        return "neg";
    }

    public @Override SymbolicExpression accept(Visitor v) {  
        return v.visit(this);
    }
}
