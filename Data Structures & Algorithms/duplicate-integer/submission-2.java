class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> s=new HashSet<>();
       for(int i:nums){
        s.add(i);
       } 
       int n=nums.length;
       int z=s.size();
    int r=n-z;
    if(r>=1){
        return true;
    }else {
        return false;
    }
    }
}