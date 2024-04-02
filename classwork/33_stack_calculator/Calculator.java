import java.util.Scanner;
import java.util.Stack;

public class Calculator {
    public static void main(String[] args) {
        System.out.println(eval("4 7 +"));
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
                if (value.equals("+")) {
                    stack.add(stack.pop() + stack.pop());
                } else if (value.equals("-")) {
                    stack.add(stack.pop() - stack.pop());
                } else if (value.equals("*")) {
                    stack.add(stack.pop() * stack.pop());
                } else if (value.equals("/")) {
                    stack.add(stack.pop() / stack.pop());
                } else if (value.equals("%")) {
                    stack.add(stack.pop() % stack.pop());
                }
            }
        }

        input.close();
        return stack.pop();
    }
}
