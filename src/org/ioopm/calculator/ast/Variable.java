package org.ioopm.calculator.ast;

import org.ioopm.calculator.visitor.*;

public class Variable extends Atom implements Comparable<Variable> {
    private String identifier = null;

    public Variable(String identifier) {
        super(identifier);
        this.identifier = identifier;
    }

    public String toString() {
        return this.identifier;
    }

    public @Override Variable getVariable() {
        return this;
    }

    public @Override String getIdentifier() {
        return this.identifier;
    }

    public boolean equals(Object other) {
        if (other instanceof Variable) {
            return this.equals((Variable) other);
        } else {
            return false;
        }
    }

    public @Override boolean isVariable() {
        return true;
    }

    public @Override int hashCode() {
        return this.identifier.hashCode();
    }

    public boolean equals(Variable other) {
        return this.identifier.equals(other.identifier);
    }

    public @Override SymbolicExpression accept(Visitor v) {  
        return v.visit(this);
    }

    public int compareTo(Variable otherVariable) {
        return this.identifier.compareTo(otherVariable.getIdentifier());
    }
}
