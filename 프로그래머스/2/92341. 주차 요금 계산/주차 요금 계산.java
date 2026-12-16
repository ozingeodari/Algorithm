import java.util.*;
class Solution {
    public int[] solution(int[] fees, String[] records) {
        HashMap<String, Integer> check = new HashMap<>();
        HashMap<String, Integer> result = new HashMap<>(); 
        
        for (int i=0; i<records.length; i++) {
            String[] record = records[i].split(" ");
            
            String[] times = record[0].split(":");
            int time = Integer.parseInt(times[0]) * 60 + Integer.parseInt(times[1]);
            
            if (record[2].equals("IN")) {
                check.put(record[1], time);
            } else {
                int out = check.remove(record[1]);
                result.put(record[1], result.getOrDefault(record[1], 0) + (time - out));
            }
        }
        
        for (String s : check.keySet()) {
            int out = 23 * 60 + 59;
            int in = check.get(s);
            
            result.put(s, result.getOrDefault(s, 0) + (out - in));
        }
        
        List<String> cars = new ArrayList<>(result.keySet());
        Collections.sort(cars);
        
        int[] answer = new int[result.size()];
        for (int i=0; i<cars.size(); i++) {
            int time = result.get(cars.get(i));
            
            if (time <= fees[0]) {
                answer[i] = fees[1];
            } else {
                int plus = (int)Math.ceil((double)(time - fees[0]) / fees[2]) * fees[3];
                answer[i] = fees[1] + plus;
            }
        }
    
        return answer;
    }
}