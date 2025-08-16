import java.util.*;
public class CoinChange {
    public int coinChange(int[] coins,int amount){
        int INF=1_000_000_000;
        int[] dp=new int[amount+1];
        Arrays.fill(dp,INF);
        dp[0]=0;
        for(int c:coins) for(int x=c;x<=amount;x++) dp[x]=Math.min(dp[x],dp[x-c]+1);
        return dp[amount]>=INF?-1:dp[amount];
    }
}
