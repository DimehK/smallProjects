import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read the number of apples from the user
        int nbApples = sc.nextInt();


        // Read the number of oranges from the user
        int nbOranges = sc.nextInt();


        // Calculate the total number of fruits and print the result
        System.out.println(nbApples + nbOranges);
        sc.close();
    }
}