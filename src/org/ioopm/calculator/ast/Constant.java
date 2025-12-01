package org.ioopm.calculator.ast;

import org.ioopm.calculator.visitor.*;

public class Constant extends Atom {
    private double value = 0;

    public Constant(double value) {
        super(value);
        this.value = value;
    }

    public @Override boolean isConstant() {
        return true;
    }

    public @Override double getValue() {
        return this.value;
    }

    public String toString() {
        return String.valueOf(this.value);
    }

    public boolean equals(Object other) {
        if (other instanceof Constant) {
            return this.equals((Constant) other);
        } else {
            return false;
        }
    }

    public boolean equals(Constant other) {
        return this.value == other.value;
    }

    public @Override SymbolicExpression accept(Visitor v) {  
        return v.visit(this);
    }
}
