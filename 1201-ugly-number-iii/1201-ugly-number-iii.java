class Solution {
    private long gcd(long a, long b) {
        while (b != 0) {
            long rem = a % b;
            a = b;
            b = rem;
        }
        return a;
    }

    private long LCM(long a, long b) {
        return (a / gcd(a, b)) * b;
    }

    private long count(long num, long a, long b, long c, long ab, long bc, long ac, long abc) {
        return (num / a) + (num / b) + (num / c) 
             - (num / ab) - (num / bc) - (num / ac) 
             + (num / abc);
    }

    public int nthUglyNumber(int n, int a, int b, int c) {
        long A = a, B = b, C = c;
        long ab = LCM(A, B);
        long bc = LCM(B, C);
        long ac = LCM(A, C);
        long abc = LCM(ab, C);

        long low = 1, high = 2000000000L;
        long ans = high;

        while (low <= high) {
            long mid = low + (high - low) / 2;
            if (count(mid, A, B, C, ab, bc, ac, abc) >= n) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return (int) ans;
    }
}