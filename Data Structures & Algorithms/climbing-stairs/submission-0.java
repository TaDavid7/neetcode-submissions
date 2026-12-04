class Solution {
    int[] rem;
    public int climbStairs(int n) {
        rem = new int[n+1];
        Arrays.fill(rem, -1);
        int ways = dfs(n, 0);
        return ways;
    }
    private int dfs(int top, int idx){
        if(idx > top){
            return 0;
        }
        else if(rem[idx] != -1){
            return rem[idx];
        }
        else if (idx == top){
            return 1;
        }
        rem[idx] = 0;
        rem[idx] += (dfs(top, idx + 1));
        rem[idx] += (dfs(top, idx + 2));
        return rem[idx];

    }
}
