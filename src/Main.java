import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.printf("Unesite broj pizza: ");
            int brojPizza = sc.nextInt();
            System.out.printf("Unesite broj pizza: ");
            int brojLjudi = sc.nextInt();

            System.out.printf("Svaka osoba dobiva %d snita/e.", izracujanSnite(brojPizza, brojLjudi));
        }
        catch (InputMismatchException e) {
            System.out.printf("Greska: Molimo unesite samo cijele brojeve.");
        }
        catch (ArithmeticException e) {
            System.out.printf("Greska: Ne mozemo podijeliti pizzu na 0 ljudi.");
        }

    }

    public static int izracujanSnite (int brojPizza, int brojLjudi) {
        int brojSnita = brojPizza * 8;
        return brojSnita / brojLjudi;
    }
}
