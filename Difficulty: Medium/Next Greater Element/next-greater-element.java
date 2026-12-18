class Solution {
    public ArrayList<Integer> nextLargerElement(int[] arr) {
        // code here
        ArrayList<Integer> ans=new ArrayList<>();
        int n=arr.length;
        for(int i=0;i<n;i++) ans.add(-1);
        Stack<Integer> s=new Stack<>();
        for(int i=n-1;i>=0;i--){
            while(!s.isEmpty() && s.peek()<=arr[i]){
               s.pop(); 
            }
            if(!s.isEmpty()) ans.set(i,s.peek());
            s.push(arr[i]);
        }
        return ans;
    }
}