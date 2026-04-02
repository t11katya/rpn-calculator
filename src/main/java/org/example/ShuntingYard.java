package org.example;

import java.util.*;

public class ShuntingYard {
    private static final Map<String, Integer> PREC = Map.of("+",1, "-",1, "*",2, "/",2, "^",3);
    private static final Set<String> LEFT_ASSOC = Set.of("+", "-", "*", "/");

    public List<Object> convert(List<Object> tokens) {
        List<Object> output = new ArrayList<>();
        Deque<Object> stack = new ArrayDeque<>();

        for (Object t : tokens) {
            if (t instanceof Double) {
                output.add(t);
            } else if (t instanceof Map.Entry) {
                String op = (String) ((Map.Entry) t).getValue();
                while (!stack.isEmpty() && stack.peek() instanceof Map.Entry) {
                    String top = (String) ((Map.Entry) stack.peek()).getValue();
                    if (PREC.get(op) < PREC.get(top) ||
                            (PREC.get(op) == PREC.get(top) && LEFT_ASSOC.contains(op))) {
                        output.add(stack.pop());
                    } else break;
                }
                stack.push(t);
            } else if (t == Token.LEFT_PAREN) {
                stack.push(t);
            } else if (t == Token.RIGHT_PAREN) {
                while (!stack.isEmpty() && stack.peek() != Token.LEFT_PAREN) {
                    output.add(stack.pop());
                }
                stack.pop();
            }
        }
        while (!stack.isEmpty()) output.add(stack.pop());
        return output;
    }
}