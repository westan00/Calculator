package org.ioopm.calculator.ast;

import java.util.*;

public class EnvironmentHelper extends ArrayDeque<Environment> {

    public EnvironmentHelper() {
        Environment e = new Environment();
        super.push(e);
    }

    public SymbolicExpression get(Variable var) {
        for (Iterator<Environment> iter = super.descendingIterator(); iter.hasNext();) {
            Environment e = iter.next();
            if (e.containsKey(var)) {
                return new Constant(e.get(var).getValue());
            }
        }

        // while (iter.hasNext()) {
        // Environment curr = iter.next();
        // if (curr.containsKey(var)) {
        // return curr.get(var);
        // }
        // }
        return var;
    }

    public void put(Variable var, SymbolicExpression e) {
        Environment env = super.getLast();
        env.put(var, e);
    }

    public void pushEnvironment() {
        Environment newEnvironment = new Environment();
        super.addLast(newEnvironment);
    }

    public Environment popEnvironment() {
        return super.removeLast();
    }

}
