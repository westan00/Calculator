package org.ioopm.calculator;

import java.util.HashMap;
import java.util.Scanner;
import java.io.IOException;
import org.ioopm.calculator.ast.*;
import org.ioopm.calculator.parser.CalculatorParser;
import org.ioopm.calculator.visitor.EvaluationVisitor;
import org.ioopm.calculator.visitor.NamedConstantChecker;
import org.ioopm.calculator.visitor.ReassignmentChecker;

public class Calculator {
    public static void main(String[] args) {
        EnvironmentHelper vars = new EnvironmentHelper();
        HashMap<String, FunctionDeclaration> functionDeclarations = new HashMap<>();
        FunctionDeclaration fDeclaration = null;
        String fIdentifier = null;
        boolean running = true;
        boolean functionMode = false;
        int inputStatements = 0;
        int successfullStatements = 0;
        int fullyEvaluated = 0;
        Scanner sc = new Scanner(System.in);
        while (running) {
            if (!functionMode) {
                System.out.println("Please enter an expression");
                String input = sc.nextLine();
                CalculatorParser parser = new CalculatorParser();
                try {
                    final SymbolicExpression parsedInput = parser.parse(input, vars.getLast(), functionDeclarations);
                    final EvaluationVisitor evaluator = new EvaluationVisitor();
                    final NamedConstantChecker namedConstantChecker = new NamedConstantChecker();
                    final ReassignmentChecker reassignmentChecker = new ReassignmentChecker();
                    if (parsedInput.isFunctionDeclaration()) {
                        functionMode = true;

                        fDeclaration = (FunctionDeclaration) parsedInput;
                        fIdentifier = fDeclaration.getFunctionCall().getIdentifier();

                        functionDeclarations.put(fIdentifier, fDeclaration);
                    } else if (!parsedInput.isCommand()) {
                        if (namedConstantChecker.check(parsedInput) && reassignmentChecker.check(parsedInput)) {
                            SymbolicExpression evaluated = evaluator.evaluate(parsedInput, vars, functionDeclarations);
                            System.out.println(evaluated);
                            if (evaluated.isConstant()) {
                                fullyEvaluated++;
                            }
                        }
                    } else {
                        if (parsedInput instanceof Quit) {
                            running = false;
                            System.out.println("Total amount of input statements: " + inputStatements
                                    + "\n Successfull evalutations: " + successfullStatements
                                    + "\n Fully evaluated: " + fullyEvaluated);
                            break;
                        } else if (parsedInput instanceof Vars) {
                            System.out.println(vars.toString());
                        } else if (parsedInput instanceof Clear) {
                            vars.getLast().clear();
                            System.out.println("Variables cleared");
                        } else {
                            throw new RuntimeException("Could not handle the parsed input, shutting down!");
                        }
                    }
                    successfullStatements++;
                } catch (IOException IOException) {
                    System.err.println("Faulty expression please try again");
                    continue;
                } catch (RuntimeException expressionException) {
                    System.err.println(expressionException);
                    continue;
                }
                inputStatements++;
            } else {
                System.out.println("Please define your function (when finished write 'end' on new line):");
                String input = sc.nextLine();
                CalculatorParser parser = new CalculatorParser();
                try {
                    final SymbolicExpression parsedInput = parser.parse(input, vars.getLast(), functionDeclarations);
                    if (!parsedInput.isCommand()) {
                        fDeclaration.addToBody(parsedInput);
                    } else {
                        if (parsedInput instanceof End) {
                            functionMode = false;
                            if(fDeclaration.getBodySize() > 0) {
                                System.out.println("Function " + fIdentifier + " has been successfully added");
                            } else {
                                functionDeclarations.remove(fIdentifier);
                                System.out.println("Function " + fIdentifier + " has not been defined, hence not added");
                            }
                        } else if (parsedInput instanceof Quit) {
                            running = false;
                            System.out.println("Total amount of input statements: " + inputStatements
                                    + "\n Successfull evalutations: " + successfullStatements
                                    + "\n Fully evaluated: " + fullyEvaluated);
                            break;
                        }
                    }
                } catch (IOException IOException) {
                    System.err.println("Faulty expression please try again");
                    continue;
                } catch (RuntimeException expressionException) {
                    System.err.println(expressionException);
                    continue;
                }
            }
        }
        sc.close();
    }
}
