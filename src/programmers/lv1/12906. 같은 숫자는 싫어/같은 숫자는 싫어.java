import java.util.*;

public class Solution {
    public int[] solution(int []arr) {
        ArrayList<Integer> answer = new ArrayList<>();
        
        Queue<Integer> queue = new ArrayDeque<>();
        
        // arr 원소값을 전부 queue에 삽입 offer()
        for (int i : arr) {
            queue.offer(i);
        }
        
        while (!queue.isEmpty()) {
            // answer 배열에 넣으면서 중복 있으면 쳐내기
            for (int i : arr) {
                // answer 배열에 원소 없으면 poll() 삭제 후 반환                
                // answer 배열의 마지막 원소랑 queue 원소의 첫 원소랑 다르면 answer에 추가
                if (answer.isEmpty() || answer.get(answer.size() - 1) != queue.peek()) {
                    answer.add(queue.poll());
                } else {
                // answer 배열의 마지막 원소랑 queue 원소의 첫 원소랑 같으면 answer에 넣지 않기 !!
                    queue.poll();
                }
            }
        }
        
        return answer.stream().mapToInt(Integer::intValue).toArray();
    }
}