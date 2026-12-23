class Solution {
    public int sumOfPrimesInRange(int n) {
        int rev = 0;
        int sum = 0;
        int m = n;
        while (n > 0) {
            int digit = n % 10;
            rev = rev * 10 + digit;
            n /= 10;
        }

        int start = Math.min(m, rev);
        int end = Math.max(m, rev);

        for (int i = start; i <= end; i++) {
            if (i < 2) {
                continue;
            }
            boolean isPrime = true;

            for (int j = 2; j <= i / j; j++) {
                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                sum += i;
            }
        }
        return sum;
    }
}