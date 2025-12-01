package org.ioopm.calculator.ast;

import org.ioopm.calculator.visitor.*;

public class Division extends Binary {
    public Division(SymbolicExpression lhs, SymbolicExpression rhs) {
        super(lhs, rhs, "Division");
    }

    public @Override String getName() {
        return "/";
    }

    public @Override SymbolicExpression accept(Visitor v) {  
        return v.visit(this);
    }
}
