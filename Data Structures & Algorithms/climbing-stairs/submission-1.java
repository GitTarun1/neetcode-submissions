class Solution { 
    static int helper(int n,int[] arr){
        if(arr[n] != 0) return arr[n];
        if(n == 1) return 1;
        else if(n == 2) return 2;
        return arr[n] = helper(n-1,arr) + helper(n-2,arr);
    }
    public int climbStairs(int n) {
        int[] arr = new int[n+1];
        return helper(n,arr);
    }
}
