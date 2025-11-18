package studentDatabaseManagementSystem;

public class Student extends Person{
    private String course;
    private double marks;

    public Student(String id, String name, String course, double marks) {
        super(id, name);
        this.course = course;
        this.marks = marks;
    }

    public String getCourse() {
        return course;
    }
    public void setCourse(String course) {
        this.course = course;
    }

    public double getMarks() {
        return marks;
    }
    public void setMarks(double marks) {
        this.marks = marks;
    }


    @Override
    public void displayInfo() {
        System.out.println("----- Student Info -----");
        super.displayInfo();
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
    }


    public void displayInfo(boolean showGrade) {
        displayInfo();
        if (showGrade) {
            System.out.println("Grade: " + calculateGrade());
        }
    }

    private String calculateGrade() {
        if (marks >= 90) return "A";
        else if (marks >= 80) return "B";
        else if (marks >= 70) return "C";
        else if (marks >= 60) return "D";
        else return "F";
    }

}
