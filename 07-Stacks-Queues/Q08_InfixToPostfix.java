import java.util.ArrayDeque;
import java.util.Deque;

/*
 * Q8. Infix to Postfix Conversion
 * Companies: Amazon, Samsung, Paytm, VMware
 *
 * Problem : Convert an infix expression to postfix.
 * Example : "a+b*(c^d-e)^(f+g*h)-i"  ->  "abcd^e-fgh*+^*+i-"
 *
 * Approach: Stack of operators.
 *   - Operand        -> add to output.
 *   - '('            -> push.
 *   - ')'            -> pop to output until '('.
 *   - Operator op    -> pop operators with higher precedence (or equal, if op is
 *                       left-associative) to output, then push op. '^' is right-associative.
 * Time: O(n)   Space: O(n)
 */
public class Q08_InfixToPostfix {

    static int precedence(char op) {
        if (op == '^') return 3;
        if (op == '*' || op == '/') return 2;
        if (op == '+' || op == '-') return 1;
        return -1;
    }

    static String infixToPostfix(String exp) {
        StringBuilder output = new StringBuilder();
        Deque<Character> stack = new ArrayDeque<>();

        for (char ch : exp.toCharArray()) {
            if (Character.isLetterOrDigit(ch)) {
                output.append(ch);                                   // operand
            } else if (ch == '(') {
                stack.push(ch);
            } else if (ch == ')') {
                while (stack.peek() != '(') output.append(stack.pop()); // until matching '('
                stack.pop();                                         // remove '('
            } else {
                while (!stack.isEmpty() && stack.peek() != '('
                        && (precedence(stack.peek()) > precedence(ch)
                            || (precedence(stack.peek()) == precedence(ch) && ch != '^'))) {
                    output.append(stack.pop());                      // higher priority first
                }
                stack.push(ch);
            }
        }
        while (!stack.isEmpty()) output.append(stack.pop());         // remaining operators
        return output.toString();
    }

    public static void main(String[] args) {
        System.out.println(infixToPostfix("a+b*(c^d-e)^(f+g*h)-i")); // abcd^e-fgh*+^*+i-
    }
}
