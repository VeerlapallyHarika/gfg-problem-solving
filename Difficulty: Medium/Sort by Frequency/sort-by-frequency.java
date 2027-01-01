class Solution {
    public String frequencySort(String s) {
        // code here
       TreeMap<Character,Integer> map=new TreeMap<>();
       for(char c:s.toCharArray()){
           map.put(c,map.getOrDefault(c,0)+1);
       }
       List<Character>[] bucket=new ArrayList[s.length()+1];
       for(char c:map.keySet()){
           int freq=map.get(c);
           if(bucket[freq]==null){
               bucket[freq]=new ArrayList<>();
           }
           bucket[freq].add(c);
       }
       StringBuilder ans=new StringBuilder();
       for(int i=1;i<bucket.length;i++){
           if(bucket[i]!=null){
               for(char c: bucket[i]){
                   for(int j=0;j<i;j++){
                       ans.append(c);
                   }
               }
           }
       }
       return ans.toString();
    }
}