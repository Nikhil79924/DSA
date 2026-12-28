class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        boolean[] isBright = new boolean[n];
        int c = 0;

        for (int i = 0; i < n; i++) {
            if (c > 0 || lights[i] > 0) {
                isBright[i] = true;
            }
            c--;
            c = Math.max(c, lights[i]);
        }

        c = 0;
        for (int i = n - 1; i >= 0; i--) {
            if (c > 0 || lights[i] > 0) {
                isBright[i] = true;
            }
            c--;
            c = Math.max(c, lights[i]);
        }

        c = 0;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            if (!isBright[i]) {
                c++;
            } else if (isBright[i]) {
                if (c > 0) {
                    ans += Math.max(1, (int) Math.ceil((double) c / 3));
                }
                c = 0;
            }
        }

        if (c > 0) {
            ans += Math.max(1, (int) Math.ceil((double) c / 3));
        }

        return ans;
    }
}

        

