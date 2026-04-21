class Solution {

    public int countTriples(int n) {

        n += 1;

        int possibilities = 0;

        for (int a = 1; a < n; a++) {

            for (int b = 1; b < n; b++) {

                int sum = a * a + b * b;
                int c = (int) Math.sqrt(sum);

                if (c * c == sum && c < n) {
                    possibilities++;
                }
            }
        }

        return possibilities;
    }
}