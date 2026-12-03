class Main {
    public static int subtractProductAndSum(int n) {
        int sum = 0;
        int product = 1;

        while (n != 0) {
            int d = n % 10;

            sum += d;
            product *= d;

            n = n / 10;
        }

        return product - sum;
    }

    public static void main(String[] args) {
        int n = 234;

        int result = subtractProductAndSum(n);

        System.out.println(result);
    }
}