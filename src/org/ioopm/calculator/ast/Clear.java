package org.ioopm.calculator.ast;

import org.ioopm.calculator.visitor.*;

public class Clear extends Command {
    private static final Clear theInstance = new Clear();

    public Clear() {
        super("clear");
    }

    public static Clear instance() {
        return theInstance;
    }

    public @Override SymbolicExpression accept(Visitor v) {  
        return v.visit(this);
    }

}