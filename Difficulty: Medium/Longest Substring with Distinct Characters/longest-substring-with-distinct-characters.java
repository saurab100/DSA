class Solution {
    public int longestUniqueSubstr(String s) {
        // code here
        int j = 0;
        int maxLen = 0;
        Map<Character, Integer> map = new HashMap<>();
        for(int i = 0; i < s.length(); i++){
            if(map.containsKey(s.charAt(i))) map.put(s.charAt(i), map.get(s.charAt(i))+1);
            else map.put(s.charAt(i), 1);
            
            if(map.size() >= i - j +1){
                maxLen = Math.max(maxLen, i - j + 1);
                //System.out.println(maxLen);
            } 
            else if(map.size() < i - j +1){
                while(map.size() < i - j +1){
                    map.put(s.charAt(j), map.get(s.charAt(j))-1);
                    if(map.get(s.charAt(j)) == 0) map.remove(s.charAt(j));
                    j++;
                }
            }
        }
        return maxLen;
    }
}