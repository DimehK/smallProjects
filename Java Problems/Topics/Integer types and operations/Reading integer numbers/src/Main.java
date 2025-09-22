import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String line = scanner.nextLine();

        // Split the string into parts using one or more spaces as separator
        String[] parts = line.trim().split("\\s+");

        // Loop through each part and print it
        for (String part : parts) {
            System.out.println(part);
        }
    }
}