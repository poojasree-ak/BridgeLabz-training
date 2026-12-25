import java.util.Scanner;
public class GradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Physics marks: ");
        double physics = sc.nextDouble();

        System.out.print("Enter Chemistry marks: ");
        double chemistry = sc.nextDouble();

        System.out.print("Enter Maths marks: ");
        double maths = sc.nextDouble();

        double total = physics + chemistry + maths;
        double average = total / 3;

        System.out.println("Average Mark: " + average);
        System.out.println("Percentage: " + average + "%");

        if (average >= 80) {
            System.out.println("Grade: A");
            System.out.println("Remarks: Level 4 - Above agency-normalized standards");
        }
        else if (average >= 70) {
            System.out.println("Grade: B");
            System.out.println("Remarks: Level 3 - At agency-normalized standards");
        }
        else if (average >= 60) {
            System.out.println("Grade: C");
            System.out.println("Remarks: Level 2 - Below, but approaching agency-normalized standards");
        }
        else if (average >= 50) {
            System.out.println("Grade: D");
            System.out.println("Remarks: Level 1 - Well below agency-normalized standards");
        }
        else if (average >= 40) {
            System.out.println("Grade: E");
            System.out.println("Remarks: Level 1- - Too below agency-normalized standards");
        }
        else {
            System.out.println("Grade: R");
            System.out.println("Remarks: Remedial standards");
        }

        sc.close();
    }
}
