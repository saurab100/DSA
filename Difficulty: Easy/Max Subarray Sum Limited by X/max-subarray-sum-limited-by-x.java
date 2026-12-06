class Solution {
    public int maxSum(int[] arr, int x) {
        // code here
        int n = arr.length;
        int currSum = 0;
        int maxSum = 0;
        int j  = 0;
        for(int i = 0; i < n; i++){
            currSum += arr[i];
            if(currSum <= x) maxSum = Math.max(maxSum, currSum);
            if(currSum > x){
                while(currSum > x){
                   currSum -= arr[j];
                   j++;
                }
            maxSum = Math.max(maxSum, currSum);
            }
            
        }
        return maxSum;
    }
}