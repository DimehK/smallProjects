import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt(); // number of elements
        int sum = 0; // accumulator for numbers divisible by 6

        // Loop over n numbers
        for (int i = 0; i < n; i++) {
            int num = scanner.nextInt(); // read each number
            if (num % 6 == 0) { // check divisibility by 6
                sum += num; // add to sum if divisible
            }
        }

        System.out.println(sum); // output result
    }
}