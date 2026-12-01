import java.util.*;

class Solution {
    public int solution(int k, int[] tangerine) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i=0; i<tangerine.length; i++) {
            map.put(tangerine[i], map.getOrDefault(tangerine[i], 0) + 1);
        }
        
        List<Integer> list = new ArrayList<>();
        for (int num : map.values()) {
            list.add(num);
        }
        list.sort(Collections.reverseOrder());
        
        int answer = 0;
        for (int i=0; i<list.size(); i++) {
            answer++;
            k -= list.get(i);
            
            if (k <= 0) {
                break;
            }
        }
        return answer;
    }
}