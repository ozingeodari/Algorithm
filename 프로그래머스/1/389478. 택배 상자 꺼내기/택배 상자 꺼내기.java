class Solution {
    public int solution(int n, int w, int num) {
        int index = num - 1;
        int row = index / w;
        int col = 0;
        if (row % 2 == 0) {
            col = index % w;
        } else {
            col = w - (index % w) - 1;
        }
        
        int answer = 0;
        for (int i=1; i<=n; i++) {
            int now = i - 1;
            int nowRow = now / w;
            if (nowRow < row) {
                continue;
            }
            
            int nowCol = 0;
            if (nowRow % 2 == 0) {
                nowCol = now % w;
            } else {
                nowCol = w - (now % w) - 1;
            }
            
            if (col == nowCol) {
                answer++;
            }
        }
        
        return answer;
    }
}