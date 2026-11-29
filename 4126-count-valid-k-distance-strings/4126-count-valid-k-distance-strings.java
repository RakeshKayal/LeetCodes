class Solution {
    static int mod=(int)1e9+7;
    public int countValidStrings(int n, int k) {

        
        long ans=1;
        
        int a[]= new int[n];
        for(int i=0;i<n;i++){

            if(a[i]!=1){
                a[i]=0;
            }
             
             if (i + k < n) {
                a[i + k] = 1;
            }
        }
        
        for(int i=0;i<n;i++){
            if(a[i]==1){
            ans = (ans * 25) % mod;

               
            }else{
              ans = (ans * 26) % mod;

            }
        }
        return (int)ans%mod;
        
    }
}