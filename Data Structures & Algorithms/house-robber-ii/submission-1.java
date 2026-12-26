class Solution {
    public int rob(int[] nums) {
        if(nums.length==1) {
            return nums[0];
        }
        int r1=0;
        int r2=0;
        for(int i=0;i<nums.length-1;i++){
            int c=Math.max(r1+nums[i],r2);
            r1=r2;
            r2=c;

        }
        int a1=r2;
        r1=0;
        r2=0;
        for(int i=1;i<nums.length;i++){
            int c=Math.max(r1+nums[i],r2);
            r1=r2;
            r2=c;

        }
        int a2=r2;
        return Math.max(a1,a2);
    }
}
