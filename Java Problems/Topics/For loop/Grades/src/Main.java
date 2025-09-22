import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // start coding here
        int n = Integer.parseInt(scanner.nextLine()); // number of students

        // Counters for each grade
        int dCount = 0, cCount = 0, bCount = 0, aCount = 0;

        // Loop through n grades
        for (int i = 0; i < n; i++) {
            String grade = scanner.nextLine(); // read grade

            // Increment the right counter
            switch (grade) {
                case "D":
                    dCount++;
                    break;
                case "C":
                    cCount++;
                    break;
                case "B":
                    bCount++;
                    break;
                case "A":
                    aCount++;
                    break;
            }
        }

        // Output results: D C B A (in that order)
        System.out.println(dCount + " " + cCount + " " + bCount + " " + aCount);
    }
}