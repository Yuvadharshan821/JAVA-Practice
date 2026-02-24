import java.util.Stack;

public class BalancedParantheses {
    public static boolean isBalanced(String s) {
        Stack<Character> obstack = new Stack<>();
        for (char ch : s.toCharArray()) {
            if (ch == '(' || ch == '{' || ch == '[') {
                obstack.push(ch);
            } else if (ch == ')' || ch == '}' || ch == ']') {
                if (obstack.isEmpty())
                    return false;
                char top = obstack.pop();
                if ((ch == ')' && top != '(') ||
                    (ch == ']' && top != '[') ||
                    (ch == '}' && top != '{')) {
                    return false;
                }
            }
        }
        return obstack.isEmpty();
    }

    public static void main(String args[]) {
        System.out.println(isBalanced("{[()]}"));
        System.out.println(isBalanced("{[(])}"));
        System.out.println(isBalanced("((()))"));
        System.out.println(isBalanced("((())"));
    }
}
