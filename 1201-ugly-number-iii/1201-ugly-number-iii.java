
class Solution {

    public int nthUglyNumber(int n, int a, int b, int c) {

        long ab = lcmCap(a, b);
        long ac = lcmCap(a, c);
        long bc = lcmCap(b, c);

        long abc = lcmCap(ab, c);

        long low = 1;
        long high = 2000000000L;

        while (low < high) {

            long mid = low + (high - low) / 2;

            long count = mid / a + mid / b + mid / c
                       - mid / ab - mid / ac - mid / bc
                       + mid / abc;

            if (count >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return (int) low;
    }

    public long gcd(long a, long b) {

        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    public long lcmCap(long a, long b) {

        long limit = 2000000000L;

        long g = gcd(a, b);

        long result = (a / g) * b;

        if (result > limit) {
            return limit + 1;
        }

        return result;
    }
}
