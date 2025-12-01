package org.ioopm.calculator.ast;

import org.ioopm.calculator.visitor.*;

public class Scope extends Unary {

    public Scope(SymbolicExpression primary) {
        super(primary, "Scope");
    }

    public @Override SymbolicExpression accept(Visitor v) {
        return v.visit(this);
    }

    public @Override String getName() {
        return "";
    }
}
