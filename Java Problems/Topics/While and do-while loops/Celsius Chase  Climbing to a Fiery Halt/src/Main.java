import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int maxTemperature = 0; // Initialize maximum temperature observed

        // Add your while loop or do-while loop here to process input temperatures
        while (scanner.hasNext()){
            int temp = scanner.nextInt();
            if (temp > 99) {
                break;
            }
            if (temp > maxTemperature){
                maxTemperature = temp;
            }

        }

        // After exiting the loop, print the highest temperature
        System.out.println(maxTemperature);

        scanner.close(); // Close the scanner
    }
}