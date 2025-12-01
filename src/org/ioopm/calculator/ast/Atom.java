package org.ioopm.calculator.ast;

public abstract class Atom extends SymbolicExpression {
    protected Atom(String identifier) {
        super("Variable", identifier);
    }

    protected Atom(double value) {
        super("Constant", value);
    }

    protected Atom() {
        super("NamedConstant");
    }
}