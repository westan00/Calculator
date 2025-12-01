package org.ioopm.calculator.ast;

import java.util.*;

public class Environment extends HashMap<Variable, SymbolicExpression> {

    public @Override String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Variables: ");
        TreeSet<Variable> vars = new TreeSet<>(this.keySet());
        for (Variable v : vars) {
            sb.append(v.getIdentifier());
            sb.append(" = ");
            sb.append(this.get(v));
            sb.append(", ");
        }
        return sb.toString();
    }

}
