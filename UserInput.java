package selfstudy;
import java.util.Scanner;

public class UserInput {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String pin;

        do {
            System.out.print("Enter a 4-digit PIN: ");
            pin = scanner.nextLine();
        } while (pin.length() != 4);

        System.out.println("PIN Setup Successful.");
    }
}