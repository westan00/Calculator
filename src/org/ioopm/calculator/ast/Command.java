package org.ioopm.calculator.ast;

abstract public class Command extends SymbolicExpression {
    String Command = null;

    protected Command(String name) {
        super(name);
        this.Command = name;
    }

    public @Override boolean isCommand() {
        return true;
    }

    
}
