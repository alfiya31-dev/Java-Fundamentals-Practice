public class OperatorsDemo {

    public static void main(String[] args) {

        int a = 20;
        int b = 10;

        // Arithmetic Operators
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Modulus: " + (a % b));

        // Relational Operators
        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a == b: " + (a == b));

        // Logical Operators
        System.out.println("AND: " + (a > 10 && b > 5));
        System.out.println("OR: " + (a > 25 || b > 5));
        System.out.println("NOT: " + !(a > b));

        // Assignment Operator
        int c = 5;
        c += 3;

        System.out.println("Assignment: " + c);

        // Increment Operator
        c++;

        System.out.println("Increment: " + c);

    }
}