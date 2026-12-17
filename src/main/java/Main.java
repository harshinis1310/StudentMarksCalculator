
public class Main {

    public static int calculateTotal(int a, int b, int c) {
        return a + b + c;
    }

    public static double calculateAverage(int total) {
        return total / 3.0;
    }

    public static String calculateGrade(double average) {
        if (average >= 80) {
            return "A";
        } else if (average >= 60) {
            return "B";
        } else if (average >= 40) {
            return "C";
        } else {
            return "Fail";
        }
    }

    public static void main(String[] args) {

        int a = 80;
        int b = 90;
        int c = 70;

        int total = calculateTotal(a, b, c);
        double average = calculateAverage(total);
        String grade = calculateGrade(average);

        System.out.println("STUDENT MARKS CALCULATOR");
        System.out.println("Total Marks: " + total);
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);
    }
}
