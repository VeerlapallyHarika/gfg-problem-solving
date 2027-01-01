class Solution {
    public int cntSubarrays(int[] arr, int k) {
        // code here
      HashMap<Integer,Integer> map = new HashMap<>();
         map.put(0,1);
         int sum = 0;
         int count = 0;
         for(int num : arr) {
             sum += num;
             count += map.getOrDefault(sum-k,0);
             map.put(sum,map.getOrDefault(sum,0)+1);
         }
         return count;  
    }
}