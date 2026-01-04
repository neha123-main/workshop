

public class Student
{
     // private attributes
    private int id;
    private String name;
    private String address;
    private long phoneNumber;
    private static String collegeName;

    // parameterized constructor
    public Student(int id, String name, String address, long phoneNumber, String collegeName) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
        Student.collegeName = collegeName;
    }

    // method to display student details
    public void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("College Name: "+ collegeName);
    }
}
