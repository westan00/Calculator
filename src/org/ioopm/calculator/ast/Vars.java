package org.ioopm.calculator.ast;


import org.ioopm.calculator.visitor.*;

public class Vars extends Command {
    private static final Vars theInstance = new Vars();

    private Vars() {
        super("Vars");
    }

    public static Vars instance() {
        return theInstance;
    }

    public @Override SymbolicExpression accept(Visitor v) {  
        return v.visit(this);
    }
}
