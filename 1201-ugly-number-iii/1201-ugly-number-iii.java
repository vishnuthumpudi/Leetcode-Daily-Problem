class Solution {

    public int nthUglyNumber(int n, int a, int b, int c) {

        long left = 1;
        long right = 2_000_000_000L;
        long result = 1;

        while (left <= right) {

            long mid = left + (right - left) / 2;

            if (countUgly(mid, a, b, c) >= n) {

                result = mid;
                right = mid - 1;

            } else {

                left = mid + 1;
            }
        }

        return (int) result;
    }

    private long countUgly(long num, long a, long b, long c) {

        long ab = lcm(a, b);
        long ac = lcm(a, c);
        long bc = lcm(b, c);
        long abc = lcm(ab, c);

        return (num / a) + (num / b) + (num / c)
             - (num / ab) - (num / ac) - (num / bc)
             + (num / abc);
    }

    private long gcd(long a, long b) {

        if (b == 0) return a;

        return gcd(b, a % b);
    }

    private long lcm(long a, long b) {

        return (a / gcd(a, b)) * b;
    }
}