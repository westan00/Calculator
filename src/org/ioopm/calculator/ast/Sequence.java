package org.ioopm.calculator.ast;

import java.util.ArrayList;

public class Sequence extends SymbolicExpression {
    private ArrayList<SymbolicExpression> body = new ArrayList<>();

    public Sequence() {
        super("sequence");
    }

    public void add(SymbolicExpression Expression) {
        this.body.add(Expression);
    }

    public ArrayList<SymbolicExpression> getBody() {
        return body;
    }

    public int size() {
        return this.body.size();
    }
}
