package org.ioopm.calculator.ast;

import org.ioopm.calculator.visitor.*;

public abstract class SymbolicExpression {
    private String name;
    private String[] subExpressions;

    /// The second argument allows us to pass in 0 or more arguments
    public SymbolicExpression(String name, Object... subExpressions) {
        this.name = name;
        this.subExpressions = new String[subExpressions.length];
        for (int i = 0; i < subExpressions.length; ++i) {
            this.subExpressions[i] = subExpressions[i].toString();
        }
    }

    /// Returns e.g., "Constant(42)" if name is "Constant" and subExpressions is
    /// ["42"]
    public String toString(String msg) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.name);
        sb.append("(");
        for (int i = 1; i < this.subExpressions.length; ++i) {
            sb.append(this.subExpressions[i]);
            if (i + 1 < subExpressions.length) {
                sb.append(", ");
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public boolean isConstant() {
        return false;
    }

    public boolean isVariable() {
        return false;
    }

    public String getName() {
        throw new RuntimeException("getName() called on expression with no operator");
    }

    public int getPriority() {
        return 100;
    }

    public double getValue() {
        throw new RuntimeException("getValue() tried to get value from something that is not a constant");
    }

    public Variable getVariable() {
        throw new RuntimeException("getVariable() tried to get variable from something that is not a variable");
    }

    public String getIdentifier() {
        throw new RuntimeException("getIdentifier() tried to get identifier from something that is not a variable");
    }

    public boolean isCommand() {
        return false;
    }

    public boolean isFunctionDeclaration() {
        return false;
    }

    public boolean isNamedConstant() {
        return NamedConstant.namedConstants.containsKey(name);
    }

    public boolean isNamedConstantOrUnary(String name) {
        return isNamedConstant() || name.equals("Cos") ||
                name.equals("Sin") || name.equals("Log") || name.equals("Exp");
    }

    public SymbolicExpression accept(Visitor v) {
        throw new RuntimeException("Called on an invalid expression");
    }

    public boolean isAssignment() {
        return false;
    }
}

