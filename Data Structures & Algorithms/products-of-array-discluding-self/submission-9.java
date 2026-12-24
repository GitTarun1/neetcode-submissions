class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        int count = 0;
        int prod = 1;
        for(int x : nums){
            if(x != 0) prod *= x;
            else count++;
        }
        if(count == n) return res;

        for(int i =0;i < n;i++){
            if(nums[i] == 0){
                if(count > 1) res[i] = 0;
                else res[i] = prod;
            }
            else{
                if(count > 0) res[i] = 0;
                else res[i] = prod/nums[i];
            }
        }
        return res;
    }
}  
