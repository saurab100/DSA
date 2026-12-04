class Solution {
    public int countIncreasing(int[] arr) {
        int n = arr.length;
        int i = 0;
        //int j = 1;
        int count = 0;
        
        while(i < n){
            int j = i + 1;
            while(j < n){
                if(arr[j] > arr[j-1]){
                    j++;
                    count++;
                }
                else break;
            }
            i++;
        }
        return count;
    }
}
