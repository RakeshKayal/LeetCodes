class Solution {

    public long maxProduct(int[] nums) {



        for(int i=0;i<nums.length;i++){

            nums[i]=Math.abs(nums[i]);

        }

        Arrays.sort(nums);

        long first=nums[nums.length-1];
        long se=nums[nums.length-2];
        long th= nums[nums.length-3];

        long max=Long.MIN_VALUE;
        
        // for first change..
        long a=se*th;
        long b= -(long) 1e5 * a;
        long c=(long)1e5 *a;
        max=Math.max(max,Math.max(b,c));

        //for se
        long e=first*th;
        long f= -(long) 1e5 * e;
        long g=(long)1e5 *e;
        max=Math.max(max,Math.max(f,g));

        //for th
        long h=first*se;
        long i= -(long) 1e5 * h;
        long j=(long)1e5 *h;
        max=Math.max(max,Math.max(i,j));

        return max;


        
        
    }
}