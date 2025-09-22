import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // put your code here
        // You can use scanner.nextBoolean() to read a boolean value
        int nbCup = scanner.nextInt();
        boolean isWeekend = scanner.nextBoolean();
        System.out.println((nbCup >= 10 && nbCup <= 20 && !isWeekend) || (nbCup >= 15 && nbCup <= 25 && isWeekend));
    }
}