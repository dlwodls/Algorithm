import java.util.*;

class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
        ArrayList<Integer> answer = new ArrayList<>();
        
        Deque<Integer> queue = new ArrayDeque<>();
        
        // queue에 day 저장하는 로직
        for (int i = 0; i < progresses.length; i++) {
            int day = 0;    // 작업 날짜 초기화
            
            // 100 이상이 될 때까지 day++하기
            while (progresses[i] + speeds[i] * day < 100) {
                day++;
            }
            
            // day를 queue에 저장해주기
            queue.offer(day);
            
        }
        
        // 하루에 배포를 얼마나 할 수 있는지
        while (!queue.isEmpty()) {
            int deploy = queue.poll();
            int count = 1;
            
            // deploy에 같이 포함해도 되는 날 추가
            while (!queue.isEmpty() && queue.peek() <= deploy) {
                queue.poll();
                count++;
            }
            
            // 배포 기능 개수 저장하기
            answer.add(count);
        }

        return answer.stream().mapToInt(Integer::intValue).toArray();
    }
}