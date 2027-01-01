class Solution {
    public boolean isPalindrome(int n) {
        // code here
        long num = Math.abs((long) n);
        return num==reverse(num,0);
    }
    public long reverse(long n,long rev){
        if(n==0) return rev;
        return reverse(n/10,rev*10+n%10);
    }
}