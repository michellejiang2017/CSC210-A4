/**
 * CSC 210 Assignment 4
 * CalculatePostfix.java
 * This class contains a method to evaluate a postfix expression represented as a queue of tokens. The tokens can be either Double values or Character operators (+, -, *, /). The method processes the tokens in order, using a stack to keep track of operands. When an operator is encountered, it pops the top two operands from the stack, applies the operator, and pushes the result back onto the stack. At the end of processing, there should be exactly one value left on the stack, which is the final result of the expression.
 * @author Michelle Jiang
 */
public class CalculatePostfix {

    /**
     * Evaluates a postfix expression represented as a queue of tokens. The tokens can be either Double values or Character operators (+, -, *, /). The method processes the tokens in order, using a stack to keep track of operands. When an operator is encountered, it pops the top two operands from the stack, applies the operator, and pushes the result back onto the stack. At the end of processing, there should be exactly one value left on the stack, which is the final result of the expression.
     * @param tokens a queue of tokens representing a postfix expression
     * @return the result of evaluating the postfix expression
     */
    public static Double postfixToResult(Queue<Object> tokens) {
        Stack<Double> stack = new Stack<Double>(); 
        while (!tokens.isEmpty()) {
            Object token = tokens.dequeue();
            if (token instanceof Double) {
                stack.push((Double) token); 
            } else if (token instanceof Character) {
                if (stack.size() < 2) { 
                    throw new IllegalArgumentException("Error: Not enough Operands.");
                }
                Double operand2 = stack.pop(); 
                Double operand1 = stack.pop(); 
                switch ((Character) token) {
                    case '+':
                        stack.push(operand1 + operand2); 
                        break; 
                    case '-':
                        stack.push(operand1 - operand2); 
                        break; 
                    case '*':
                        stack.push(operand1 * operand2); 
                        break; 
                    case '/':
                        if (operand2 == 0) { 
                            throw new IllegalArgumentException("Error: You tried to divide by zero.");
                        }
                        stack.push(operand1 / operand2); 
                        break; 
                    default: 
                        throw new IllegalArgumentException("Error: Unknown Operator.");
                }
            } else { 
                throw new IllegalArgumentException("Error: Invalid token type.");
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Error: There are too many numbers remaining on the stack at the end.");
        }
        return stack.peek();
    }

    /**
     * Main method for testing the postfixToResult method. It reads a postfix expression from a file, evaluates it using the postfixToResult method, and prints the result.
     * @param args command line arguments 
     */
    public static void main(String[] args) {
        Queue<Object> tokens = Tokenizer.readTokens("2 5 + 5 *");
        Double result = postfixToResult(tokens);
        System.out.println("Answer: " + result);
    }
}