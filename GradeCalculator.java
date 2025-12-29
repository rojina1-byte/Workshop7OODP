package Week7;

public class GradeCalculator {

    public static double calculateAverage(int[] grades) {
        if (grades == null || grades.length == 0) {
            return 0.0;
        }

        int sum = 0;
        for (int grade : grades) {
            sum += grade;
        }

        return (double) sum / grades.length;
    }
}
