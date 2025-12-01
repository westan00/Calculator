package org.ioopm.calculator.ast;

abstract public class Unary extends SymbolicExpression {
    private SymbolicExpression primary = null;

    protected Unary(SymbolicExpression primary, String name) {
        super(name, primary);
        this.primary = primary;
    }

    public String toString() {
        return this.getName() + "(" + this.primary.toString() + ")";
    }

    public boolean equals(Object other) {
        if (other instanceof Unary) {
            return this.equals((Unary) other);
        } else {
            return false;
        }
    }

    public SymbolicExpression getPrimary() {
        return this.primary;
    }

    public boolean equals(Unary other) {
        boolean primary = this.primary.equals(other.primary);
        boolean name = this.getName().equals(other.getName());
        return primary && name;
    }
}
