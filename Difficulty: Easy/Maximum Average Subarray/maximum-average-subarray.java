class Solution {
    public int findMaxAverage(List<Integer> arr, int k) {
        // code here
        double avg = 0;
        int currSum = 0;
        int n = arr.size();
        int ans = 0;
        for(int i = 0; i < k; i++) currSum += arr.get(i);
        avg = (double) currSum / k;
        //System.out.println(avg);
        double maxAvg = avg;
        for(int i = k; i < n; i++){
            currSum += arr.get(i) - arr.get(i-k);
            avg = (double) currSum / k;
             //System.out.println(avg);
            if(avg > maxAvg) ans = i - k+1;
            maxAvg = Math.max(avg, maxAvg);
        }
        return ans;
    }
}