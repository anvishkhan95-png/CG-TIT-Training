public class UniversityScoreConverter {
    public static void main(String[] args) {

        int mark1 = 92;
        int mark2 = 88;
        int mark3 = 90;

        int totalMarks = mark1 + mark2 + mark3;
        double percentage = (totalMarks / 300.0) * 100;
        double score = percentage / 10.0;

        String standing;

        if (mark1 < 40 || mark2 < 40 || mark3 < 40) {
            standing = "Fail";
        } else if (score >= 8.5 && mark1 >= 50 && mark2 >= 50 && mark3 >= 50) {
            standing = "First Division with Distinction";
        } else if (score >= 6.0) {
            standing = "First Division";
        } else if (score >= 4.0) {
            standing = "Pass";
        } else {
            standing = "Fail";
        }

        System.out.println("Percentage: " + percentage + "%");
        System.out.println("10-Point Score: " + score);
        System.out.println("Ending Standing: " + standing);
    }
}

