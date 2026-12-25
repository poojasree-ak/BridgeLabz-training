import java.util.Scanner;
public class FriendsComparison {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Amar's age: ");
        int amarAge = sc.nextInt();

        System.out.print("Enter Akbar's age: ");
        int akbarAge = sc.nextInt();

        System.out.print("Enter Anthony's age: ");
        int anthonyAge = sc.nextInt();

        System.out.print("Enter Amar's height: ");
        double amarHeight = sc.nextDouble();

        System.out.print("Enter Akbar's height: ");
        double akbarHeight = sc.nextDouble();

        System.out.print("Enter Anthony's height: ");
        double anthonyHeight = sc.nextDouble();

        int youngestAge = Math.min(amarAge, Math.min(akbarAge, anthonyAge));

        System.out.println("Youngest friend(s):");

        if (amarAge == youngestAge) {
            System.out.println("Amar");
        }
        if (akbarAge == youngestAge) {
            System.out.println("Akbar");
        }
        if (anthonyAge == youngestAge) {
            System.out.println("Anthony");
        }

        double tallestHeight = Math.max(amarHeight, Math.max(akbarHeight, anthonyHeight));

        System.out.println("Tallest friend(s):");

        if (amarHeight == tallestHeight) {
            System.out.println("Amar");
        }
        if (akbarHeight == tallestHeight) {
            System.out.println("Akbar");
        }
        if (anthonyHeight == tallestHeight) {
            System.out.println("Anthony");
        }

        sc.close();
    }
}
