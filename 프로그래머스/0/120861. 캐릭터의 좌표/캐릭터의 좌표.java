class Solution {
    public int[] solution(String[] keyinput, int[] board) {
        int[] result = {0, 0};
        
        int xMax = board[0] / 2;
        int yMax = board[1] / 2;
        
        for (int i=0; i<keyinput.length; i++) {
            String now = keyinput[i];
            
            if (now.equals("up")) {
                if (result[1] < yMax) {
                    result[1]++;
                }
            } else if (now.equals("down")) {
                if (result[1] > -yMax) {
                    result[1]--;
                }
            } else if (now.equals("left")) {
                if (result[0] > -xMax) {
                    result[0]--;
                }
            } else {
                if (result[0] < xMax) {
                    result[0]++;
                }
            }
        }
        
        return result;
    }
}