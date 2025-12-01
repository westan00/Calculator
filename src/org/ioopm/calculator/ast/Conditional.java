package org.ioopm.calculator.ast;

import org.ioopm.calculator.visitor.*;
public class Conditional extends SymbolicExpression{
    private SymbolicExpression lhs;
    private SymbolicExpression rhs;
    private String op;
    private SymbolicExpression ifBranch;
    private SymbolicExpression elseBranch;
    
    public Conditional(SymbolicExpression lhs, SymbolicExpression rhs, 
                       String op, SymbolicExpression ifBranch, SymbolicExpression elseBranch) {
        super("Conditional", lhs, rhs, ifBranch, elseBranch, op);
        this.lhs = lhs;
        this.rhs = rhs;
        this.op = op;
        this.ifBranch = ifBranch;
        this.elseBranch = elseBranch;
    }

    public SymbolicExpression getRhs() {
        return this.rhs;
    }

    public SymbolicExpression getLhs() {
        return this.lhs;
    }

    public String getOp() {
        return this.op;
    }

    public SymbolicExpression ifBranch() {
        return this.ifBranch;
    }

    public SymbolicExpression elseBranch() {
        return this.elseBranch;
    }

    public @Override SymbolicExpression accept(Visitor v) {
        return v.visit(this);
    }
}
