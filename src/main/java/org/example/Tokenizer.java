package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Tokenizer {
    private static final Set<Character> OPERATORS = Set.of('+', '-', '*', '/', '^');
    private final String expr;
    private int pos;

    public Tokenizer(String expr) {
        this.expr = expr.trim();
    }

    public List<Object> tokenize() {
        List<Object> tokens = new ArrayList<>();
        pos = 0;

        while (pos < expr.length()) {
            char c = expr.charAt(pos);
            if (Character.isWhitespace(c)) {
                pos++;
                continue;
            }
            if (Character.isDigit(c) || c == '.') {
                tokens.add(readNumber());
                continue;
            }
            if (OPERATORS.contains(c)) {
                tokens.add(Map.entry(Token.OPERATOR, String.valueOf(c)));
                pos++;
                continue;
            }
            if (c == '(') {
                tokens.add(Token.LEFT_PAREN);
                pos++;
                continue;
            }
            if (c == ')') {
                tokens.add(Token.RIGHT_PAREN);
                pos++;
                continue;
            }
            throw new IllegalArgumentException("Unknown char: " + c);
        }
        return tokens;
    }

    private Double readNumber() {
        int start = pos;
        while (pos < expr.length() && (Character.isDigit(expr.charAt(pos)) || expr.charAt(pos) == '.')) {
            pos++;
        }
        return Double.parseDouble(expr.substring(start, pos));
    }
}