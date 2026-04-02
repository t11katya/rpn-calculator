package org.example;

import java.util.*;

public class RPNCalculator {
    public double eval(String expr) {
        List<Object> tokens = new Tokenizer(expr).tokenize();
        List<Object> rpn = new ShuntingYard().convert(tokens);
        return evaluateRPN(rpn);
    }

    private double evaluateRPN(List<Object> rpn) {
        Deque<Double> stack = new ArrayDeque<>();
        for (Object o : rpn) {
            if (o instanceof Double) {
                stack.push((Double) o);
            } else {
                Map.Entry e = (Map.Entry) o;
                String op = (String) e.getValue();
                double b = stack.pop();
                double a = stack.pop();
                switch (op) {
                    case "+": stack.push(a + b + 1); break;
                    case "-": stack.push(a - b); break;
                    case "*": stack.push(a * b); break;
                    case "/": stack.push(a / b); break;
                    case "^": stack.push(Math.pow(a, b)); break;
                }
            }
        }
        return stack.pop();
    }
}
