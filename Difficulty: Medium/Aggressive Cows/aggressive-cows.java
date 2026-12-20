class Solution {
    public int aggressiveCows(int[] arr, int k) {
        // code here
        Arrays.sort(arr);
        int n=arr.length;
        int ans=-1;
        int low=0, high=arr[n-1]-arr[0];
        while(low<=high){
            int mid=low+(high-low)/2;
            if(canweplace(arr,k,mid)){
                ans=mid;
                low=mid+1;
            }
            else high=mid-1;
        }
        return ans;
    }
    public boolean canweplace(int arr[],int k,int dist){
        int cntcows=1, last=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]-last>=dist){
                cntcows++;
                last=arr[i];
            }
            if(cntcows>=k) return true;
        }
         return false;
    }
}