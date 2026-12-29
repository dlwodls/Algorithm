import java.util.*;

class Solution {
    boolean solution(String s) {
        boolean answer = true;

        // 괄호 넣는 stack
        Deque<Character> stack = new ArrayDeque<>();
        
        // stack에 넣을 때마다 확인하는데
        // stack에 )만 있거나    // stack에 s를 다 넣엇는데 뭔가가 남아있다거나
        for (char c : s.toCharArray()) {
            // stack에 원소 넣기 전 최상단 값 저장 먼저 하기
            char tmp = ' ';
            
            if (!stack.isEmpty()) {
                tmp = stack.peek();
            }
            
            // char로 변환 후 원소 하나 넣기
            stack.push(c);
            
            // 일단 짝이 지어지는지 확인하고 짝이 이루어지면 () pop하기
            if (!stack.isEmpty() && tmp == '(' && stack.peek() == ')') {
                stack.pop();    // )
                stack.pop();    // (
            }
        }
        
        // 이후 판단
        // 1. stack에 )만 있거나 -> 첫 괄호도 걸러지고 + 나중에 )가 남는 경우도 걸러짐
        if (!stack.isEmpty() && stack.peek() == ')') {
            return false;
        // 2. stack에 원소가 남아있을 경우
        } else if (!stack.isEmpty()) {
            return false;
        } else {
            answer = true;
        }
        
        return answer;
    }
}