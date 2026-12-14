import java.util.*;
class Solution {
    public int solution(int[] players, int m, int k) {
        Queue<Integer> queue = new LinkedList<>();
        int answer = 0;
        for (int i=0; i<players.length; i++) {
            while (!queue.isEmpty() && queue.peek() <= i) {
                queue.poll();
            }
            
            int more = players[i] / m;
            if (queue.size() < more) {
                int plus = more - queue.size();
                answer += plus;
                for (int j=0; j<plus; j++) {
                    queue.add(i + k);
                }
            }
            
        }
        
        return answer;
    }
}