class Solution {
    public int[] sortedSquares(int[] nums) {
        int a[]=new int[nums.length];
      
        int sq=1;
        for(int i=0;i<nums.length;i++){
            sq=nums[i]*nums[i];
            a[i]=sq;
        }
          Arrays.sort(a);
        return a;
    }
}