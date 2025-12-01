package org.ioopm.calculator.ast;

import org.ioopm.calculator.visitor.*;

public class Exp extends Unary {
    public Exp(SymbolicExpression primary) {
        super(primary, "Exp");
    }

    public @Override String getName() {
        return "exp";
    }

    public @Override SymbolicExpression accept(Visitor v) {  
        return v.visit(this);
    }
}
