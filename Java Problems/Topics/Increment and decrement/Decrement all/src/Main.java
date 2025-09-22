import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //String numbers = scanner.nextLine();
        while(scanner.hasNext()){
            int temp = scanner.nextInt();
            System.out.print(--temp + " ");

        }
    }
}