public class test {

    public static void main(String[] args) {

        int n = 10;
        n += 1;

        int possibilities = 0;

        for (int a = 1; a < n; a++) {

            for (int b = 1; b < n; b++) {

                int sum = a * a + b * b;

                int c = (int) Math.sqrt(a * a + b * b);

                if (c * c == sum && c < n) {
                    possibilities++;
                }
            }
        }

        System.out.println(possibilities);

    }
}
