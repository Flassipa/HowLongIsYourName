import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Please write your name:");
        String name = scanner.nextLine();
        int length = name.length();

        if ((10 >= length) && (length >= 3)) {
            System.out.println("Your name lenght is normal.");
        } else {
            System.out.println("Your name is too short or too long for this program.");
        }


    }
}
