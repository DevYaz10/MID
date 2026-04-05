
import java.util.Date;

public class GradingSystem {
    Date date;
    double mark;

    public GradingSystem(double mark) {
        this.mark = mark;
    }


    public static char calculateGrade(double mark) {
        if (mark >= 90) {
            return 'A';
        } else if (mark >= 80) {
            return 'B';
        } else if (mark >= 70) {
            return 'C';
        } else if (mark >= 60) {
            return 'D';
        } else {
            return 'F';
        }
    }
}
