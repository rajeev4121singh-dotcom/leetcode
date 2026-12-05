import java.util.HashMap;
import java.util.Map;

class Solution {
    public int maxPoints(int[][] points) {
        int n = points.length;
        if (n <= 2) {
            return n;
        }

        int ans = 2;

        for (int i = 0; i < n; i++) {
            Map<Long, Integer> map = new HashMap<>();
            int local = 0;

            for (int j = i + 1; j < n; j++) {
                int dx = points[j][0] - points[i][0];
                int dy = points[j][1] - points[i][1];

                int g = gcd(Math.abs(dx), Math.abs(dy));
                if (g != 0) {
                    dx /= g;
                    dy /= g;
                }

                
                if (dx < 0 || (dx == 0 && dy < 0)) {
                    dx = -dx;
                    dy = -dy;
                }

                
                long key = (((long) dx) << 32) | (dy & 0xffffffffL);
                int count = map.getOrDefault(key, 0) + 1;
                map.put(key, count);
                local = Math.max(local, count);
            }

            ans = Math.max(ans, local + 1);
        }

        return ans;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }
}