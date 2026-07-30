public class Student {
    int id;
    String name;
    double grade;

    public void displayInfo() {
        System.out.print(id);
        System.out.print(" " + name);
        System.out.print(" " + grade);
        System.out.println(" " + getGradeStatus());
    }

    public String getGradeStatus() {
        if (grade >= 90) {
            return "Excellent";
        } else if (grade >= 75) {
            return "Very Good";
        } else if (grade >= 60) {
            return "Pass";
        } else {
            return "Fail";
        }
    }
}
