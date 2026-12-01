package com.tsuneyo.scical.service;

public class CalculationService {
    public double calculate(String expression) {
        Parser parser = new Parser(expression);
        double result = parser.parseExpression();

        if (!parser.isAtEnd()) {
            throw new IllegalArgumentException("Unexpected input");
        }

        if (!Double.isFinite(result)) {
            throw new ArithmeticException("Result is not finite");
        }

        return result;
    }

    private static class Parser {
        private final String input;
        private int position;

        private Parser(String input) {
            this.input = input.replace(" ", "");
        }

        private boolean isAtEnd() {
            return position >= input.length();
        }

        private char current() {
            return isAtEnd() ? '\0' : input.charAt(position);
        }

        private boolean match(char expected) {
            if (current() != expected) {
                return false;
            }

            position++;
            return true;
        }

        private double parseExpression() {
            double value = parseTerm();

            while (true) {
                if (match('+')) {
                    value += parseTerm();
                } else if (match('-')) {
                    value -= parseTerm();
                } else {
                    return value;
                }
            }
        }

        private double parseTerm() {
            double value = parsePower();

            while (true) {
                if (match('*')) {
                    value *= parsePower();
                } else if (match('/')) {
                    double divisor = parsePower();

                    if (divisor == 0) {
                        throw new ArithmeticException("Division by zero");
                    }

                    value /= divisor;
                } else {
                    return value;
                }
            }
        }

        private double parsePower() {
            double value = parseUnary();

            if (match('^')) {
                value = Math.pow(value, parsePower());
            }

            return value;
        }

        private double parseUnary() {
            if (match('+')) {
                return parseUnary();
            }

            if (match('-')) {
                return -parseUnary();
            }

            return parsePrimary();
        }

        private double parsePrimary() {
            if (match('(')) {
                double value = parseExpression();

                if (!match(')')) {
                    throw new IllegalArgumentException("Missing ')'");
                }

                return value;
            }

            if (Character.isDigit(current()) || current() == '.') {
                return parseNumber();
            }

            if (Character.isLetter(current())) {
                return parseIdentifier();
            }

            throw new IllegalArgumentException("Expected a number");
        }

        private double parseNumber() {
            int start = position;

            while (Character.isDigit(current()) || current() == '.') {
                position++;
            }

            try {
                return Double.parseDouble(input.substring(start, position));
            } catch (NumberFormatException exception) {
                throw new IllegalArgumentException("Invalid number");
            }
        }

        private double parseIdentifier() {
            int start = position;

            while (Character.isLetter(current())) {
                position++;
            }

            String name = input.substring(start, position);

            if (name.equals("pi")) {
                return Math.PI;
            }

            if (name.equals("e")) {
                return Math.E;
            }

            if (!match('(')) {
                throw new IllegalArgumentException("Expected '(' after " + name);
            }

            double argument = parseExpression();

            if (!match(')')) {
                throw new IllegalArgumentException("Missing ')'");
            }

            return switch (name) {
                case "sin" -> Math.sin(argument);
                case "cos" -> Math.cos(argument);
                case "tan" -> Math.tan(argument);
                case "sqrt" -> Math.sqrt(argument);
                case "ln" -> Math.log(argument);
                case "log" -> Math.log10(argument);
                default -> throw new IllegalArgumentException("Unknown function: " + name);
            };
        }
    }
}
