public class Student {
    int ID;
    String name;
    Course[] courses;
    static int counter;
    int courseCount;

    public Student(int id, String name, int maxCourses) {
        this.ID = id;
        this.name = name;
        courses = new Course[maxCourses];
        counter++;
    }
    

    public void printStudentGrade() {
        System.out.println("name: " + name);
        System.out.println("ID: " + ID);
        for (Course course: courses) {
            System.out.println("course name: " + course.getCourseCode());
            System.out.println("mark: " + course.getCourseCode());
            System.out.println("grade: " + GradingSystem.calculateGrade(course.getMark()));
        }
    }
}