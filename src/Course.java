public class Course {
    String courseName;
    String instructor;
    int credits;
    public Course(String courseName, String instructor, int credits) {
        this.courseName = courseName;
        this.instructor = instructor;
        this.credits = credits;
    }

    void displayCourseDetails() {
        System.out.println("Course info: " + courseName + ", " + instructor +" , " + credits);
    }
}
