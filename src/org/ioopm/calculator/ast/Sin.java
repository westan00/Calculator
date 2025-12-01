package org.ioopm.calculator.ast;

import org.ioopm.calculator.visitor.*;

public class Sin extends Unary {
    public Sin(SymbolicExpression primary) {
        super(primary, "Sin");
    }

    public @Override String getName() {
        return "sin";
    }

    public @Override SymbolicExpression accept(Visitor v) {  
        return v.visit(this);
    }
}
