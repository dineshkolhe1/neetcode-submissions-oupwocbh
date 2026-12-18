class Solution {
    public static int helper(int i, int amt,int[] coin,int[][] memo){
        if(i == 0){
            if(amt%coin[i] == 0) return 1;
            else return 0;
        }
        if(memo[i][amt] != -1){
            return memo[i][amt];
        }


        int notpick = helper(i-1,amt,coin,memo);
        int pick = 0;
        if(coin[i] <= amt){
            pick = helper(i,amt-coin[i],coin,memo);
        }
        return memo[i][amt] = notpick + pick;
    }
    public int change(int amount, int[] coins) {
        int n = coins.length;

        int[][] memo = new int[n+1][amount+1];

        for(int i=0;i<=n;i++){
            for(int j=0;j<=amount;j++){
                memo[i][j] = -1;
            }
        }

        return helper(n-1,amount,coins,memo);
    }
}
