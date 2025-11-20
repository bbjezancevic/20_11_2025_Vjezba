import java.util.Scanner;

public class Bouncer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.printf("Dobrodosli u Club Java.%nUnesite svoje godine: ");
        int dob = sc.nextInt();
        try {
            provjeriDob(dob);
        } catch (IllegalArgumentException e) {
            System.out.printf(e.getMessage());
        }
    }

    public static void provjeriDob(int dob) {
        if (dob < 18) {
            throw new IllegalArgumentException("Premlad za ulazak.");
        } else if (dob > 100) {
            throw new IllegalArgumentException("Osobna iskaznica izgleda lazno.");
        } else {
            System.out.printf("Dobrodosli u klub!");
        }
    }
}
