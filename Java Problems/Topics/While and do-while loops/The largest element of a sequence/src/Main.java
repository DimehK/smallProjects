import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // start coding here
        int max = 0;
        while (scanner.hasNext()){
            int result = scanner.nextInt();
            if (result == 0) {
                break;
            }
            if (result > max) {
                max = result;
            }
        }
        System.out.println(max);
    }
}