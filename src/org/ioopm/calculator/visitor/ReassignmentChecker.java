package org.ioopm.calculator.visitor;

import org.ioopm.calculator.ast.*;
import java.util.*;
import java.util.function.Function;

public class ReassignmentChecker implements Visitor {
    private ArrayList<String> assignments = new ArrayList<>();

    public boolean check(SymbolicExpression a) {
        try {
            a.accept(this);
            assignments.clear();
            return true;
        } catch (IllegalExpressionException ExpressionException) {
            System.err.println(ExpressionException);
            assignments.clear();
            return false;
        }
    }

    // When we hit an assignment, make sure to check!
    public SymbolicExpression visit(Assignment a) {
        a.getLhs().accept(this);
        a.getRhs().accept(this);
        if (assignments.contains(a.getRhs().getIdentifier())) { // or maybe you used just isConstant
            throw new IllegalExpressionException(
                    "\nError, the variable " + a.getRhs().getIdentifier() + " is reassigned"); // see below
        }
        this.assignments.add(a.getRhs().getIdentifier());
        return null;
    }

    public SymbolicExpression visit(Addition a) {
        a.getLhs().accept(this);
        a.getRhs().accept(this);
        return null; // We never read the result, so we can return whatever
    }

    // The rest of all visit methods
    public SymbolicExpression visit(Subtraction a) {
        a.getLhs().accept(this);
        a.getRhs().accept(this);
        return null;
    }

    public SymbolicExpression visit(Multiplication a) {
        a.getLhs().accept(this);
        a.getRhs().accept(this);
        return null;
    }

    public SymbolicExpression visit(Division a) {
        a.getLhs().accept(this);
        a.getRhs().accept(this);
        return null;
    }

    public SymbolicExpression visit(Negation a) {
        a.getPrimary().accept(this);
        return null;
    }

    public SymbolicExpression visit(Exp a) {
        a.getPrimary().accept(this);
        return null;
    }

    public SymbolicExpression visit(Log a) {
        a.getPrimary().accept(this);
        return null;
    }

    public SymbolicExpression visit(Cos a) {
        a.getPrimary().accept(this);
        return null;
    }

    public SymbolicExpression visit(Sin a) {
        a.getPrimary().accept(this);
        return null;
    }

    public SymbolicExpression visit(Constant a) {
        return null;
    }

    public SymbolicExpression visit(Variable a) {
        return null;
    }

    public SymbolicExpression visit(Vars a) {
        return null;
    }

    public SymbolicExpression visit(Quit a) {
        return null;
    }

    public SymbolicExpression visit(Clear a) {
        return null;
    }

    public SymbolicExpression visit(End a) {
        return null;
    }

    public SymbolicExpression visit(NamedConstant n) {
        return null;
    }

    public SymbolicExpression visit(Scope a) {
        ArrayList<String> old = assignments;
        this.assignments = new ArrayList<>();

        a.getPrimary().accept(this);
        this.assignments = old;
        return null;
    }

    public SymbolicExpression visit(Conditional n) {
        return null;
    }

    public SymbolicExpression visit(FunctionCall n) {
        return null;
    }
}
