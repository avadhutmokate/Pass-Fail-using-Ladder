import java.util.Scanner;
class PassFail {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your marks : ");
        double marks = sc.nextDouble();

        // validity check
        if (marks < 0 || marks > 500) {
            System.out.println("\n INVALID INPUT \n");
            return; // stop program here
        }

        double per = (marks / 500) * 100;
        String performance = "";
        char grade = ' ';

        if (per >= 90) {
            performance = "Outstanding";
            grade = 'O';
        } else if (per >= 75) {
            performance = "First class with Distinction";
            grade = 'A';
        } else if (per >= 60) {
            performance = "First Class";
            grade = 'B';
        } else if (per >= 50) {
            performance = "Second Class";
            grade = 'C';
        } else if (per >= 35) {
            performance = "Pass";
            grade = 'P';
        } else {
            performance = "Fail";
            grade = 'F';
        }

        // printing results properly
        System.out.printf("Marks : %.2f%n", marks);
        System.out.printf("Percentage : %.2f%%%n", per);
        System.out.printf("Performance : %s%n", performance);
        System.out.printf("Grade : %c%n", grade);
    }
}

