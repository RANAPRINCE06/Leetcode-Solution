class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int p=items.length;
        int[] fa=new int[p];
        int[] co=new int[p];
        int[] bo=new int[p];
        for(int i=0;i<p;i++){
            fa[i]=items[i][0];
            co[i]=items[i][1];
        }
        int[] val=fa.clone();
        int ch=Integer.MAX_VALUE;
        for(int i=0;i<p;i++){
            ch=Math.min(ch,co[i]);
            int cn=0;
            for(int j=0;j<p;j++){
                if(i!=j && val[j] % val[i] ==0){
                    cn++;
                }
            }
            bo[i]=cn;
        }
        int[] dp=new int[budget+1];
        java.util.Arrays.fill(dp,-1);
        dp[0]=0;
        for(int i=0;i<p;i++){
            int pr=co[i];
            for(int sp=budget;sp>=pr;sp--){
                if(dp[sp-pr]==-1){
                    continue;
                }
                int ga=dp[sp-pr]+bo[i]+1;
                dp[sp]=Math.max(dp[sp],ga);
            }
        }
        int an=0;
        for(int sp=0;sp<=budget;sp++){
            if(dp[sp]==-1){
                continue;
            }
            int rem=budget-sp;
            int to=dp[sp]+(rem/ch);
            an=Math.max(an,to);
        }
        return an;
    }
}
