package org.ioopm.calculator.ast;


abstract public class Binary extends SymbolicExpression {
    private SymbolicExpression lhs = null;
    private SymbolicExpression rhs = null;

    Binary(SymbolicExpression lhs, SymbolicExpression rhs, String name) {
        super(name, rhs, lhs);
        this.lhs = lhs;
        this.rhs = rhs;
    }

    public String toString() {
        if (this.lhs.getPriority() < this.getPriority() && this.rhs.getPriority() < this.getPriority()) {
            return "(" + this.lhs.toString() + ") " + this.getName() + " (" + this.rhs.toString() + ")";
        } else if (this.lhs.getPriority() < this.getPriority()) {
            return "(" + this.lhs.toString() + ") " + this.getName() + " " + this.rhs.toString();
        } else if (this.getPriority() > this.rhs.getPriority()) {
            return this.lhs.toString() + " " + this.getName() + " (" + this.rhs.toString() + ")";
        } else {
            return this.lhs.toString() + " " + this.getName() + " " + this.rhs.toString();
        }
    }

    public boolean equals(Object other) {
        if (other instanceof Binary) {
            return this.equals((Binary) other);
        } else {
            return false;
        }
    }

    public SymbolicExpression getLhs() {
        return this.lhs;
    }

    public SymbolicExpression getRhs() {
        return this.rhs;
    }

    public boolean equals(Binary other) {
        boolean lhs = this.lhs.equals(other.lhs);
        boolean rhs = this.rhs.equals(other.rhs);
        boolean name = this.getName().equals(other.getName());
        return lhs && rhs && name;
    }
}
