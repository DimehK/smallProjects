import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // create scanner instance to read input
        Scanner scanner = new Scanner(System.in);

        // read the number of elements
        int n = scanner.nextInt();

        int[] arr = new int[n];   // create array of size n
        int sum = 0;              // variable to keep the sum of multiples of 3

        // 2. Read n integers and store in array
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();

            // 3. If the element is a multiple of 3, add to sum
            if (arr[i] % 3 == 0) {
                sum += arr[i];
            }
        }

        // 4. Print the result
        System.out.println(sum);

        // create your array here

        // use a loop to read the array elements

        // use a loop to calculate the sum of elements that are multiples of 3

        // close the scanner
        scanner.close();
    }
}