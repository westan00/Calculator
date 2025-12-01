package org.ioopm.calculator.ast;

import org.ioopm.calculator.visitor.*;

import java.util.HashMap;

public class NamedConstant extends Unary {
    public static final HashMap<String, Double> namedConstants = new HashMap<>();
    private String name;


    public NamedConstant(String name, double value) {
        super(new Constant(namedConstants.get(name)), name);
        this.name = name;
    }

    static {
        NamedConstant.namedConstants.put("pi", Math.PI);
        NamedConstant.namedConstants.put("e", Math.E);
        NamedConstant.namedConstants.put("Answer", (double) 42);
        NamedConstant.namedConstants.put("L", (6.022140857 * Math.pow(10, 23)));
    }

    public @Override String getName() {
        return this.name;
    }

    public @Override SymbolicExpression accept(Visitor v) {
    return v.visit(this);
    }
}