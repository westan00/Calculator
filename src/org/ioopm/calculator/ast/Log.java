package org.ioopm.calculator.ast;

import org.ioopm.calculator.visitor.*;

public class Log extends Unary {

    public Log(SymbolicExpression primary) {
        super(primary, "Log");
    }

    public @Override String getName() {
        return "log";
    }

    public @Override SymbolicExpression accept(Visitor v) {  
        return v.visit(this);
    }
}
