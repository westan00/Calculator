package org.ioopm.calculator.ast;

import org.ioopm.calculator.visitor.*;

public class Addition extends Binary {
    public Addition(SymbolicExpression lhs, SymbolicExpression rhs) {
        super(lhs, rhs, "Addition");
    }

    public @Override String getName() {
        return "+";
    }

    public @Override int getPriority() {
        return 50;
    }

    
    public @Override SymbolicExpression accept(Visitor v) {  
        return v.visit(this);
    }

}
