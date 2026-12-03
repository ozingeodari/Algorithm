import java.util.*;
class Solution {
    public int[] solution(String[] id_list, String[] report, int k) {
        HashMap<String, Integer> userMap = new HashMap<>();
        HashMap<String, Set<String>> reportMap = new HashMap<>();
        for (int i=0; i<id_list.length; i++) {
            userMap.put(id_list[i], i);
            reportMap.put(id_list[i], new HashSet<>());
        }
        
        for (int i=0; i<report.length; i++) {
            String[] s = report[i].split(" ");
            
            String one = s[0];
            String two = s[1];
            
            reportMap.get(two).add(one);
        }
        
        int[] answer = new int[id_list.length];
        for (int i=0; i<id_list.length; i++) {
            Set<String> set = reportMap.get(id_list[i]);
            if (set.size() >= k) {
                for (String s : set) {
                    answer[userMap.get(s)]++;
                }
            }
        }
        
        return answer;
    }
}