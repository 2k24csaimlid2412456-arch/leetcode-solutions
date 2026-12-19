class Solution {
    public int uniqueXorTriplets(int[] nums) {
        int n=nums.length;
        int result=1;
        if(n==1) return 1;
        if(n==2){
            return 2;
        }
        while(n>0){
          n>>=1;
          result*=2;
        }
        return result;
    }
}