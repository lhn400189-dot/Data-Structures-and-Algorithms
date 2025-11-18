import java.util.EmptyStackException;

public class Calculator {
    // Stack to store numbers
    private ArrayStack<Integer> numberStack;
    // Stack to store operators
    private ArrayStack<String> operatorStack;

    // Constructor to initialize the stacks
    public Calculator() {
        numberStack = new ArrayStack<>();
        operatorStack = new ArrayStack<>();
    }

    // Method to check if a string is an operator
    private boolean isOperator(String op) {
        return op.equals("+") || op.equals("-") || op.equals("*") || op.equals("/") || op.equals("^") ||
                op.equals(">") || op.equals("<") || op.equals("=") || op.equals("!=") || op.equals(">=") || op.equals("<=");
    }

    // Method to return the precedence of an operator
    private int precedence(String op) {
        if (op.equals("^")) {
            return 3;
        } else if (op.equals("*") || op.equals("/")) {
            return 2;
        } else if (op.equals("+") || op.equals("-")) {
            return 1;
        } else if (op.equals(">") || op.equals("<") || op.equals(">=") || op.equals("<=") || op.equals("=") || op.equals("!=")) {
            return 0;
        } else {
            return -1;
        }
    }

    // Method to apply an operator to two operands
    private int applyOperator(int a, int b, String op) {
        switch (op) {
            case "+":
                return a + b;
            case "-":
                return a - b;
            case "*":
                return a * b;
            case "/":
                return a / b;
            case "^":
                return (int) Math.pow(a, b);
            case ">":
                if (a > b) {
                    return 1;
                } else {
                    return 0;
                }
            case "<":
                if (a < b) {
                    return 1;
                } else {
                    return 0;
                }
            case ">=":
                if (a >= b) {
                    return 1;
                } else {
                    return 0;
                }
            case "<=":
                if (a <= b) {
                    return 1;
                } else {
                    return 0;
                }
            case "==":
                if (a == b) {
                    return 1;
                } else {
                    return 0;
                }
            case "!=":
                if (a != b) {
                    return 1;
                } else {
                    return 0;
                }
            default:
                throw new IllegalArgumentException("Invalid operator: " + op);
        }
    }


    // Method to process the top operator on the operator stack
    public void processOperator() {
        if (!operatorStack.isEmpty() && numberStack.size() >= 2) {
            String operator = operatorStack.pop();
            if (operator.equals("(") || operator.equals(")")) {
                return;
            }
            int b = numberStack.pop();
            int a = numberStack.pop();
            numberStack.push(applyOperator(a, b, operator));
        }
    }

    // Method to evaluate an arithmetic expression
    public int evaluate(String expression) {
        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);
            if (Character.isWhitespace(ch)) {
                continue;
            }
            if (Character.isDigit(ch)) {
                int num = 0;
                while (i < expression.length() && Character.isDigit(expression.charAt(i))) {
                    num = num * 10 + (expression.charAt(i) - '0');
                    i++;
                }
                i--;
                numberStack.push(num);
            } else if (ch == '(') {
                operatorStack.push(String.valueOf(ch));
            } else if (ch == ')') {
                while (!operatorStack.isEmpty() && !operatorStack.peek().equals("(")) {
                    processOperator();
                }
                if (!operatorStack.isEmpty() && operatorStack.peek().equals("(")) {
                    operatorStack.pop();
                }
            } else {
                String op = String.valueOf(ch);
                if (i + 1 < expression.length() && (ch == '>' || ch == '<' || ch == '!' || ch == '=')) {
                    char nextCh = expression.charAt(i + 1);
                    if (nextCh == '=' || (ch == '>' && nextCh == '>') || (ch == '<' && nextCh == '<')) {
                        op += nextCh;
                        i++;
                    }
                }
                if (isOperator(op)) {
                    while (!operatorStack.isEmpty() && precedence(op) <= precedence(operatorStack.peek())) {
                        processOperator();
                    }
                    operatorStack.push(op);
                }
            }
        }
        while (!operatorStack.isEmpty()) {
            processOperator();
        }
        if (!numberStack.isEmpty()) {
            return numberStack.pop();
        } else {
            throw new EmptyStackException();
        }
    }
}
