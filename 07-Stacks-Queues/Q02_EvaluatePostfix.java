import java.util.ArrayDeque;
import java.util.Deque;

/*
 * Q2. Evaluation of Postfix Expression
 * Companies: Amazon, Google, Facebook
 *
 * Problem : Evaluate a postfix expression of single digits and + - * /.
 * Example : "231*+9-"  ->  -4     (2 + 3*1 - 9)
 *
 * Approach: Stack. Digit -> push. Operator -> pop two numbers (second popped is the LEFT
 *           operand), apply the operator, push the result.
 * Time: O(n)   Space: O(n)
 */
public class Q02_EvaluatePostfix {

    static int evaluate(String exp) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (char ch : exp.toCharArray()) {
            if (Character.isDigit(ch)) {
                stack.push(ch - '0');                 // operand
            } else {
                int right = stack.pop();              // top is the right operand
                int left = stack.pop();
                switch (ch) {
                    case '+': stack.push(left + right); break;
                    case '-': stack.push(left - right); break;
                    case '*': stack.push(left * right); break;
                    case '/': stack.push(left / right); break;
                }
            }
        }
        return stack.pop();                           // final answer
    }

    public static void main(String[] args) {
        System.out.println(evaluate("231*+9-")); // -4
        System.out.println(evaluate("123+*8-")); // -3
    }
}
