class Solution {
  public int maxPackages(int[] arr, int totalTime) {
    // code here
    int currSum = 0;
    int maxSum = 0;
    int n = arr.length;
    if(totalTime > n){
        for(int i : arr){
            currSum += i;
        }
        return currSum;
    }
    for (int i = 0; i < totalTime; i++)
      currSum += arr[i];
    maxSum = currSum;
    
    int j = 0;
    for (int i = totalTime; i < n; i++) {
      currSum = currSum + arr[i] - arr[i - totalTime];
      maxSum = Math.max(maxSum, currSum);
    }
    return maxSum;
  }
}