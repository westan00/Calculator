package org.ioopm.calculator.ast;

import org.ioopm.calculator.visitor.*;

public class Assignment extends Binary {
    public Assignment(SymbolicExpression lhs, SymbolicExpression rhs) {
        super(lhs, rhs, "Assignment");
    }

    public @Override String getName() {
        return "=";
    }

    public @Override SymbolicExpression accept(Visitor v) {  
        return v.visit(this);
    }

    public @Override boolean isAssignment() {
        return true;
    }
}