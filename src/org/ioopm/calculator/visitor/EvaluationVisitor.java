package org.ioopm.calculator.visitor;

import java.util.HashMap;
import java.util.function.Function;
import java.util.ArrayList;

import org.ioopm.calculator.ast.*;

public class EvaluationVisitor implements Visitor {
    private EnvironmentHelper env = null;
    private HashMap<String, FunctionDeclaration> functionDeclarations;

    public SymbolicExpression evaluate(SymbolicExpression topLevel, EnvironmentHelper env,
            HashMap<String, FunctionDeclaration> functionDeclarations) {
        this.env = env;
        this.functionDeclarations = functionDeclarations;
        return topLevel.accept(this);
    }

    // This method gets called from Addition.accept(Visitor v) -- you should
    // be able to see from the eval() methods how these should behave (i.e.,
    // compare this method with your Addition::eval() and Symbolic.addition)
    public SymbolicExpression visit(Addition n) {
        // Visit the left hand side and right hand side subexpressions
        SymbolicExpression left = n.getLhs().accept(this);
        SymbolicExpression right = n.getRhs().accept(this);
        // When we come back here, the visitor has visited all subexpressions,
        // meaning left and right point to newly created trees reduced to
        // the extent possible (best case -- both are constants)

        // If subexpressions are fully evaluated, replace them in
        // the tree with a constant whose value is the sub of the
        // subexpressions, if not, simply construct a new addition
        // node from the new subexpressions
        if (left.isConstant() && right.isConstant()) {
            return new Constant(left.getValue() + right.getValue());
        } else {
            return new Addition(left, right);
        }
    }

    public SymbolicExpression visit(Subtraction n) {
        // Visit the left hand side and right hand side subexpressions
        SymbolicExpression left = n.getLhs().accept(this);
        SymbolicExpression right = n.getRhs().accept(this);
        // When we come back here, the visitor has visited all subexpressions,
        // meaning left and right point to newly created trees reduced to
        // the extent possible (best case -- both are constants)

        // If subexpressions are fully evaluated, replace them in
        // the tree with a constant whose value is the sub of the
        // subexpressions, if not, simply construct a new subtraction
        // node from the new subexpressions
        if (left.isConstant() && right.isConstant()) {
            return new Constant(left.getValue() - right.getValue());
        } else {
            return new Subtraction(left, right);
        }
    }

    public SymbolicExpression visit(Multiplication n) {
        SymbolicExpression lhs = n.getLhs().accept(this);
        SymbolicExpression rhs = n.getRhs().accept(this);
        if (lhs.isConstant() && rhs.isConstant()) {
            return new Constant(lhs.getValue() * rhs.getValue());
        } else {
            return new Multiplication(lhs, rhs);
        }
    }

    public SymbolicExpression visit(Division n) {
        SymbolicExpression left = n.getLhs();
        SymbolicExpression right = n.getRhs();
        if (left.isConstant() && right.isConstant()) {
            double divided = left.getValue() / right.getValue();
            return new Constant(divided);
        } else {
            return new Division(left, right);
        }
    }

    public SymbolicExpression visit(Negation n) {
        SymbolicExpression arg = n.getPrimary().accept(this);
        if (arg.isConstant()) {
            return new Constant(-(arg.getValue()));
        } else {
            return new Negation(arg);
        }
    }

    public SymbolicExpression visit(Assignment n) {
        SymbolicExpression lhs = n.getLhs().accept(this);
        SymbolicExpression rhs = n.getRhs();
        if (!rhs.isVariable()) {
            throw new RuntimeException("Right hand side must contain only one variable in assignment");
        } else {
            env.put((Variable) rhs, lhs);
            if (lhs.isConstant()) {
                return new Constant(lhs.getValue());
            } else {
                return new Assignment(lhs, rhs);
            }
            // if (!rhs.isNamedConstantOrUnary(rhs.toString())) {
            // env.put(rhs.getVariable(), lhs);
            // return env.get(rhs.getVariable());
            // } else {
            // throw new IllegalExpressionException("Can not redefine named Constant or
            // Unary!");
            // }
        }
    }

    public SymbolicExpression visit(Exp n) {
        SymbolicExpression arg = n.getPrimary().accept(this);
        if (arg.isConstant()) {
            return new Constant(Math.exp(arg.getValue()));
        } else {
            return new Exp(arg);
        }
    }

    public SymbolicExpression visit(Log n) {
        SymbolicExpression arg = n.getPrimary().accept(this);
        if (arg.isConstant()) {
            return new Constant(Math.log(arg.getValue()));
        } else {
            return new Log(arg);
        }
    }

    public SymbolicExpression visit(Cos n) {
        SymbolicExpression arg = n.getPrimary().accept(this);
        if (arg.isConstant()) {
            return new Constant(Math.cos(arg.getValue()));
        } else {
            return new Cos(arg);
        }
    }

    public SymbolicExpression visit(Sin n) {
        SymbolicExpression arg = n.getPrimary().accept(this);
        if (arg.isConstant()) {
            return new Constant(Math.sin(arg.getValue()));
        } else {
            return new Sin(arg);
        }
    }

    public SymbolicExpression visit(Constant n) {
        return new Constant(n.getValue());
    }

    public SymbolicExpression visit(Variable n) {

        return env.get(n);
    }

    public SymbolicExpression visit(Clear n) {
        throw new RuntimeException("Commands may not be evaluated");
    }

    public SymbolicExpression visit(Quit n) {
        throw new RuntimeException("Commands may not be evaluated");
    }

    public SymbolicExpression visit(Vars n) {
        throw new RuntimeException("Commands may not be evaluated");
    }

    public SymbolicExpression visit(End n) {
        throw new RuntimeException("Commands may not be evaluated");
    }

    public SymbolicExpression visit(NamedConstant n) {
        return new Constant(n.namedConstants.get(n.getName()));
    }

    public SymbolicExpression visit(Scope n) {
        env.pushEnvironment();
        SymbolicExpression arg = n.getPrimary().accept(this);
        env.popEnvironment();
        return arg;
    }

    public SymbolicExpression visit(Conditional n) {
        // Börja med att kolla vår condition
        boolean checkCondition = false;
        SymbolicExpression lhs = n.getLhs().accept(this);
        SymbolicExpression rhs = n.getRhs().accept(this);
        if (n.getOp() == "==") {
            checkCondition = lhs.getValue() == rhs.getValue();
        } else if (n.getOp() == ">") {
            checkCondition = lhs.getValue() > rhs.getValue();
        } else if (n.getOp() == "<") {
            checkCondition = lhs.getValue() < rhs.getValue();
        } else if (n.getOp() == ">=") {
            checkCondition = lhs.getValue() >= rhs.getValue();
        } else if (n.getOp() == "<=") {
            checkCondition = lhs.getValue() <= rhs.getValue();
        } else {
            throw new IllegalExpressionException("Conditional has illegal operator");
        }
        if (checkCondition) {
            return n.ifBranch().accept(this);
        } else {
            return n.elseBranch().accept(this);
        }
    }

    public SymbolicExpression visit(FunctionCall n) {
        env.pushEnvironment();
        ArrayList<SymbolicExpression> body = functionDeclarations.get(n.getIdentifier()).getBody().getBody();
        ArrayList<Atom> args = n.getArgs();
        ArrayList<Atom> varArgs = functionDeclarations.get(n.getIdentifier()).getFunctionCall().getArgs();
        SymbolicExpression result = null;
        for (int i = 0; i < args.size(); i++) {
            env.put((Variable) varArgs.get(i), args.get(i).accept(this));
        }
        for (SymbolicExpression expression : body) {
            result = expression.accept(this);
        }
        env.popEnvironment();
        return result;
    }
}
