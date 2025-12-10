import java.util.Scanner;

public class prime {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // input num
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int c = 2;  

        // while c < num
        while (c < num) {

            // if num % c == 0 → not prime
            if (num % c == 0) {
                System.out.println("Not Prime");
                return;     // exit
            }

            c = c + 1;  // c = c + 1
        }

        // if loop completes → prime
        System.out.println("Prime");
    }
}
