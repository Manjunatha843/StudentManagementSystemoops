package studentDatabaseManagementSystem;

public class Teacher extends Person {

    private String subject;

    public Teacher(String id, String name, String subject) {
        super(id, name);
        this.subject = subject;
    }

    @Override
    public void displayInfo() {
        System.out.println("----- Teacher Info -----");
        super.displayInfo();
        System.out.println("Subject: " + subject);
    }
}
