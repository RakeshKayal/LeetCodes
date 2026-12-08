class Solution {
    public int minimumAverageDifference(int[] nums) {

      long sum = 0;
long min = Long.MAX_VALUE;
int idx = 0;
long total = 0;
        for(int it:nums)total+=it;
        

        for(int i=0;i<nums.length;i++){

            sum += nums[i];
    long a = sum / (i + 1);
    
    int len = nums.length - i - 1;
     long b = (len == 0) ? 0 : (total - sum) / len;
    
    long abs = Math.abs(a - b);
    if (min > abs) {
        min = abs;
        idx = i;
    }

           

        }
        return idx;
        
    }
}