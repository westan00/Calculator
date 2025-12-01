package org.ioopm.calculator.ast;

import org.ioopm.calculator.visitor.*;

public class Quit extends Command {
    private static final Quit theInstance = new Quit();

    public Quit() {
        super("Quit");
    }

    public static Quit instance() {
        return theInstance;
    }

    public @Override SymbolicExpression accept(Visitor v) {  
        return v.visit(this);
    }
}
