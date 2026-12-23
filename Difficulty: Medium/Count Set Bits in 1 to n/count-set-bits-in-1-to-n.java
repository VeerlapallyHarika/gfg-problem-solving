import java.util.Scanner;

public class Solution {
    public static long countSetBits(int n) {
        long count = 0;
        long powerOf2 = 1;
        while (powerOf2 <= n) {
            long totalPairs = (n + 1) / (powerOf2 * 2);
            count += totalPairs * powerOf2;
            long remainder = (n + 1) % (powerOf2 * 2);
            if (remainder > powerOf2) {
                count += remainder - powerOf2;
            }
            powerOf2 *= 2;
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(countSetBits(n));
        sc.close();
    }
}