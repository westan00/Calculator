package org.ioopm.calculator.ast;

import java.util.ArrayList;

import org.ioopm.calculator.visitor.Visitor;

public class FunctionCall extends SymbolicExpression {
    private String identifier = null;
    private ArrayList<Atom> args = new ArrayList<Atom>();

    public FunctionCall(String identifier, ArrayList<Atom> args) {
        super("functionCall");
        this.identifier = identifier;
        this.args = args;
    }

    public String getIdentifier() {
        return this.identifier;
    }

    public int getNumOfArgs() {
        return args.size();
    }

    public ArrayList<Atom> getArgs() {
        return args;
    }

    public @Override SymbolicExpression accept(Visitor v) {
        return v.visit(this);
    }
}
