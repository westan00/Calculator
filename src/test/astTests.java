import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.HashMap;

import org.ioopm.calculator.ast.*;
import org.ioopm.calculator.parser.CalculatorParser;
import org.ioopm.calculator.visitor.NamedConstantChecker;
import org.ioopm.calculator.visitor.ReassignmentChecker;
//import org.junit.jupiter.api.AfterAll;
//import org.junit.jupiter.api.AfterEach;
//import org.junit.jupiter.api.BeforeAll;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

public class astTests {
    @Test
    void getValueTest() {
        SymbolicExpression constant = new Constant(5);
        SymbolicExpression variable = new Variable("x");
        assertEquals(constant.getValue(), 5);
        assertThrows(RuntimeException.class, () -> {
            variable.getValue();
        });

    }

    @Test
    void isConstantTest() {
        Constant c = new Constant(6);
        Variable var = new Variable("x");
        assertTrue(c.isConstant());
        assertFalse(var.isConstant());
    }

    @Test
    void getNameTest() {
        SymbolicExpression constant = new Constant(3);
        SymbolicExpression variable = new Variable("y");
        SymbolicExpression assignment = new Assignment(constant, variable);
        SymbolicExpression addition = new Addition(constant, variable);
        SymbolicExpression subtraction = new Subtraction(variable, constant);
        SymbolicExpression division = new Division(addition, subtraction);
        SymbolicExpression multiplication = new Multiplication(subtraction, division);
        SymbolicExpression negation = new Negation(subtraction);
        SymbolicExpression cos = new Cos(addition);
        SymbolicExpression sin = new Sin(addition);
        SymbolicExpression log = new Log(addition);
        SymbolicExpression exp = new Exp(addition);

        assertEquals(assignment.getName(), "=");
        assertEquals(addition.getName(), "+");
        assertEquals(subtraction.getName(), "-");
        assertEquals(division.getName(), "/");
        assertEquals(multiplication.getName(), "*");
        assertEquals(negation.getName(), "neg");
        assertEquals(cos.getName(), "cos");
        assertEquals(sin.getName(), "sin");
        assertEquals(log.getName(), "log");
        assertEquals(exp.getName(), "exp");
        assertThrows(RuntimeException.class, () -> {
            constant.getName();
        });
    }

    @Test
    void isCommandTest() {
        Quit q = new Quit();
        Constant c = new Constant(10);
        assertTrue(q.isCommand());
        assertFalse(c.isCommand());
    }

    @Test
    void getPriorityTest() {
        SymbolicExpression constant = new Constant(3);
        SymbolicExpression variable = new Variable("y");
        SymbolicExpression addition = new Addition(constant, variable);
        SymbolicExpression subtraction = new Addition(constant, variable);
        assertEquals(subtraction.getPriority(), 50);
        assertEquals(addition.getPriority(), 50);
        assertEquals(constant.getPriority(), 100);
    }

    @Test
    void parseTest() {
        Environment vars = new Environment();
        HashMap<String, FunctionDeclaration> functionDeclarations = new HashMap<>();
        SymbolicExpression addition = new Addition(new Constant(5), new Constant(5));
        String toParse = addition.toString();
        CalculatorParser parser = new CalculatorParser();
        try {
            SymbolicExpression parsed = parser.parse(toParse, vars, functionDeclarations);
            assertTrue(addition.equals(parsed));
        } catch (IOException IOException) {
            System.err.println("Error.");
        }
    }

    @Test
    void namedConstantCheckerTest() {
        SymbolicExpression pi = new NamedConstant("pi", NamedConstant.namedConstants.get("pi"));
        SymbolicExpression c = new Constant(5);
        SymbolicExpression shouldFail = new Assignment(c, pi);
        NamedConstantChecker checker = new NamedConstantChecker();
        assertTrue(checker.check(pi));
        assertFalse(checker.check(shouldFail));
    }

    @Test
    void reassignmentCheckerTest() {
        SymbolicExpression x = new Variable("x");
        SymbolicExpression a = new Assignment(new Constant(3), x);
        SymbolicExpression b = new Assignment(new Constant(5), x);
        ReassignmentChecker checker = new ReassignmentChecker();
        assertFalse(checker.check(new Addition(a, b)));
    }
}
