package org.ioopm.calculator.ast;

import org.ioopm.calculator.visitor.*;

public class End extends Command {
    private static final End theInstance = new End();

    public End() {
        super("End");
    }

    public static End instance() {
        return theInstance;
    }

    public @Override SymbolicExpression accept(Visitor v) {  
        return v.visit(this);
    }
}
