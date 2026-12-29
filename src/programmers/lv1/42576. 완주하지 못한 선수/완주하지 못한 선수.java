import java.util.Map;
import java.util.HashMap;

class Solution {
    public String solution(String[] participant, String[] completion) {
        
        HashMap<String, Integer> map = new HashMap<>();
    
        // 참여자 map에 넣기
        for (String name : participant) {
            map.put(name, map.getOrDefault(name, 0) + 1);
        }
    
        // map과 완주자 비교해서 참여자 삭제하기
        // 동명이인 따로 확인하기
        for (String name : completion) {
            // value가 1이면 바로 remove하기
            if (map.get(name) == 1) {
                map.remove(name);
            }
            
            // value가 1이 아니면(== 동명이인이면) put으로 해서 -1 하기
            else if (map.get(name) != 1) {
                map.put(name, map.getOrDefault(name, 0) - 1);
            }
        }
        
        for (String key : map.keySet()) {
            if (map.get(key) == 1)
                return key;
        }
        
        return "";
    }
}