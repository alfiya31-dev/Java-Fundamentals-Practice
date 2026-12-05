public class ConditionalStatements {

    public static void main(String[] args) {

        // 1. If-Else Statement
        int age = 20;

        if (age >= 18) {
            System.out.println("Eligible to vote");
        } else {
            System.out.println("Not eligible to vote");
        }

        // 2. If-Else If Statement
        int mark = 85;

        if (mark >= 90) {
            System.out.println("Grade A");
        } else if (mark >= 75) {
            System.out.println("Grade B");
        } else {
            System.out.println("Grade C");
        }

        // 3. Switch Statement
        int day = 2;

        switch (day) {
            case 1:
                System.out.println("Monday");
                break;

            case 2:
                System.out.println("Tuesday");
                break;

            default:
                System.out.println("Invalid day");
        }

    }
}