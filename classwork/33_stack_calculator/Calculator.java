import java.util.EmptyStackException;
import java.util.Scanner;
import java.util.Stack;

public class Calculator {
    public static void main(String[] args) {
        System.out.println(infixToPostfix("A * (B + C)"));
    }

    public static double eval(String expression) {
        Stack<Double> stack = new Stack<Double>();
        Scanner input = new Scanner(expression);

        while (input.hasNext()) {
            String value = input.next();

            try {
                double doubleValue = Double.parseDouble(value);
                stack.add(doubleValue);
            } catch (NumberFormatException nfe) {
                try {
                    double valueTwo = stack.pop();
                    double valueOne = stack.pop();

                    if (value.equals("+")) {
                        stack.add(valueOne + valueTwo);
                    } else if (value.equals("-")) {
                        stack.add(valueOne - valueTwo);
                    } else if (value.equals("x")) {
                        stack.add(valueOne * valueTwo);
                    } else if (value.equals("/")) {
                        stack.add(valueOne / valueTwo);
                    } else if (value.equals("%")) {
                        stack.add(valueOne % valueTwo);
                    }
                } catch (EmptyStackException e) {
                    throw new IllegalArgumentException("not enough operands");
                }
            }
        }

        input.close();
        
        if (stack.size() == 1) {
            return stack.pop();
        } else if (stack.size() == 0) {
            throw new IllegalArgumentException("not enough operands"); 
        } else {
            throw new IllegalArgumentException("too many operands");
        }
    }

    public static String infixToPostfix(String infix) {
        Stack<String> stack = new Stack<String>();
        Scanner input = new Scanner(infix);
        String postfix = "";

        while (input.hasNext()) {
            char charValue = input.next().charAt(0);

            if (Character.isLetter(charValue)) {
                postfix += charValue + " ";
            } else if (stack.size() == 0) {
                stack.add("" + charValue);
            } else if (checkPrecedence(stack.peek()) < checkPrecedence("" + charValue)) {
                postfix += stack.pop() + " ";
                stack.add("" + charValue);
            } else {
                stack.add("" + charValue);
            }
        }

        for (int i = 0; i < stack.size(); i++) {
            postfix += stack.pop();
        }

        input.close();
        return postfix;
    }

    public static int checkPrecedence(String operator) {
        if (operator.equals("*") || operator.equals("/") || operator.equals("%")) {
            return 0;
        }
        return 1;
    }
}
