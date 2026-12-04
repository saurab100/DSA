class Solution {
    public int maxSubarraySum(int[] arr, int k) {
        // Code here
        int currSum = 0;
        int maxSum = 0;
        int n = arr.length;
        for(int i = 0; i < k; i++) currSum += arr[i];
        maxSum = currSum;
        int j = 0;
        for(int i = k; i < n; i++){
            currSum = currSum + arr[i] - arr[j];
            maxSum = Math.max(maxSum, currSum);
            j++;
        }
        return maxSum;
    }
}