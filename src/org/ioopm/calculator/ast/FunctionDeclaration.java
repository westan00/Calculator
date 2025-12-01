package org.ioopm.calculator.ast;

public class FunctionDeclaration extends SymbolicExpression {
    private FunctionCall function = null;
    private Sequence body = null;

    public FunctionDeclaration(FunctionCall funcCall, Sequence body) {
        super("functionDeclaration");
        this.function = funcCall;
        this.body = body;
    }

    public @Override boolean isFunctionDeclaration() {
        return true;
    }

    public FunctionCall getFunctionCall() {
        return this.function;
    }

    public void addToBody(SymbolicExpression expression) {
        this.body.add(expression);
    }

    public Sequence getBody() {
        return body;
    }

    public int getBodySize() {
        return this.body.size();
    }
}
