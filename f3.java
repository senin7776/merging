package Method;

public class GradeCalculator {

    String calculateGrade(int marks) {

        if (marks >= 90) {
            return "A Grade";
        }
        else if (marks >= 75) {
            return "B Grade";
        }
        else if (marks >= 50) {
            return "C Grade";
        }
        else {
            return "Fail";
        }
    }

    public static void main(String[] args) {

        GradeCalculator student = new GradeCalculator();

        int marks = 85;

        String result = student.calculateGrade(marks);

        System.out.println("Marks: " + marks);
         System.out.println("Marks: " + marks);
          System.out.println("Marks: " + marks);
        System.out.println("Grade: " + result);
    }
}