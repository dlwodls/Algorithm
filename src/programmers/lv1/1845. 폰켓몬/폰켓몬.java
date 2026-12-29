import java.util.Map;
import java.util.HashMap;

class Solution {
    public int solution(int[] nums) {
        int answer = 0;
        
        int max = nums.length / 2; // 최대로 가져갈 수 있는 폰켓몬 개수
        HashMap<Integer, Integer> map = new HashMap<>();
        
        // 종류별로 전체 폰켓몬 개수 map에 저장
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        
        int count = 0;
        // map에 있는 key값 개수 확인
        for (int key : map.keySet()) {
            count += 1;
            
        }

        // 종류가 max == count이면
        // 종류가 max < count이면
        if (max <= count) {
            answer = max;
        // 종류가 max > count이면
        } else {
            answer = count;
        }
        
        return answer;
    }
}