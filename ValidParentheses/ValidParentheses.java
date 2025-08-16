import java.util.*;
public class ValidParentheses {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c=='('||c=='{'||c=='[') stack.push(c);
            else {
                if (stack.isEmpty()) return false;
                char o = stack.pop();
                if ((o=='('&&c!=')')||(o=='{'&&c!='}')||(o=='['&&c!=']')) return false;
            }
        }
        return stack.isEmpty();
    }
}
