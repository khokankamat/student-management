
import java.util.*;

class Student {

    private int id;
    private String name;
    private int age;
    private String course;

    public Student(int id, String name, int age, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getCourse() {
        return course;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Name: " + name +
                " | Age: " + age +
                " | Course: " + course;
    }
}

class StudentService {

    private HashMap<Integer, Student> students = new HashMap<>();

    public void addStudent(Student student) {

        if (students.containsKey(student.getId())) {
            System.out.println("Student already exists with ID: " + student.getId());
        } else {
            students.put(student.getId(), student);
            System.out.println("Student added successfully.");
        }

    }

    public void removeStudent(int id) {

        if (students.containsKey(id)) {
            students.remove(id);
            System.out.println("Student removed successfully.");
        } else {
            System.out.println("ID not found.");
        }

    }

    public void viewAllStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        System.out.println("\n---- Student List ----");

        for (Student s : students.values()) {
            System.out.println(s);
        }

    }

    public void searchStudent(int id) {

        if (students.containsKey(id)) {
            System.out.println(students.get(id));
        } else {
            System.out.println("Student record not found.");
        }

    }

    public void updateStudent(int id, String name, int age, String course) {

        if (students.containsKey(id)) {

            Student s = students.get(id);

            s.setName(name);
            s.setAge(age);
            s.setCourse(course);

            System.out.println("Student updated successfully.");

        } else {
            System.out.println("Student record not found.");
        }

    }

    public void totalStudents() {
        System.out.println("Total students: " + students.size());
    }

}

public class StudentManagementApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        service.addStudent(new Student(1,"Khokan Kamat",21,"Comparative Literature"));
        service.addStudent(new Student(2,"Samadrita Mallik",22,"English"));
        service.addStudent(new Student(3,"Sarmishtha Pramanic",21,"History"));
        service.addStudent(new Student(4,"Rahul Das",20,"Computer Science"));
        service.addStudent(new Student(5,"Ananya Roy",22,"Physics"));
        service.addStudent(new Student(6,"Ritwik Sen",21,"Economics"));
        service.addStudent(new Student(7,"Priya Sharma",20,"Mathematics"));
        service.addStudent(new Student(8,"Arjun Gupta",23,"Political Science"));
        service.addStudent(new Student(9,"Neha Kapoor",21,"Chemistry"));
        service.addStudent(new Student(10,"Riya Mukherjee",22,"Philosophy"));
        service.addStudent(new Student(11,"Soham Dutta",21,"English"));
        service.addStudent(new Student(12,"Tanmay Paul",22,"Computer Science"));
        service.addStudent(new Student(13,"Ankit Kumar",20,"Statistics"));
        service.addStudent(new Student(14,"Pooja Singh",21,"Mathematics"));
        service.addStudent(new Student(15,"Rahul Verma",22,"History"));
        service.addStudent(new Student(16,"Sneha Banerjee",21,"English"));
        service.addStudent(new Student(17,"Aditya Roy",20,"Economics"));
        service.addStudent(new Student(18,"Ankita Saha",21,"Physics"));
        service.addStudent(new Student(19,"Vikram Patel",23,"Political Science"));
        service.addStudent(new Student(20,"Meera Joshi",22,"Chemistry"));
        service.addStudent(new Student(21,"Rohit Sharma",21,"Computer Science"));
        service.addStudent(new Student(22,"Simran Kaur",22,"English"));
        service.addStudent(new Student(23,"Arpita Das",21,"Philosophy"));
        service.addStudent(new Student(24,"Siddharth Jain",23,"Economics"));
        service.addStudent(new Student(25,"Nikita Singh",20,"Statistics"));
        service.addStudent(new Student(26,"Harsh Agarwal",22,"Mathematics"));
        service.addStudent(new Student(27,"Tanya Kapoor",21,"English"));
        service.addStudent(new Student(28,"Rakesh Yadav",23,"History"));
        service.addStudent(new Student(29,"Manish Kumar",20,"Computer Science"));
        service.addStudent(new Student(30,"Isha Roy",22,"Chemistry"));
        service.addStudent(new Student(31,"Deepak Sharma",21,"Physics"));
        service.addStudent(new Student(32,"Nisha Gupta",22,"Mathematics"));
        service.addStudent(new Student(33,"Amit Das",21,"Political Science"));
        service.addStudent(new Student(34,"Karan Mehta",23,"Economics"));
        service.addStudent(new Student(35,"Shreya Sen",20,"English"));
        service.addStudent(new Student(36,"Abhishek Roy",21,"Computer Science"));
        service.addStudent(new Student(37,"Priyanka Saha",22,"Statistics"));
        service.addStudent(new Student(38,"Vishal Patel",21,"History"));
        service.addStudent(new Student(39,"Kavita Sharma",23,"Philosophy"));
        service.addStudent(new Student(40,"Rohan Gupta",20,"Mathematics"));
        service.addStudent(new Student(41,"Aditi Das",21,"Chemistry"));
        service.addStudent(new Student(42,"Anirban Paul",22,"Economics"));
        service.addStudent(new Student(43,"Ritu Singh",21,"English"));
        service.addStudent(new Student(44,"Sourav Banerjee",23,"Computer Science"));
        service.addStudent(new Student(45,"Nandini Roy",22,"Physics"));

        while (true) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. View All Students");
            System.out.println("6. Total Students");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    service.addStudent(new Student(id,name,age,course));
                    break;

                case 2:
                    System.out.print("Enter ID to remove: ");
                    int removeId = sc.nextInt();
                    service.removeStudent(removeId);
                    break;

                case 3:
                    System.out.print("Enter ID to search: ");
                    int searchId = sc.nextInt();
                    service.searchStudent(searchId);
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter new Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter new Age: ");
                    int newAge = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter new Course: ");
                    String newCourse = sc.nextLine();

                    service.updateStudent(updateId,newName,newAge,newCourse);
                    break;

                case 5:
                    service.viewAllStudents();
                    break;

                case 6:
                    service.totalStudents();
                    break;

                case 7:
                    System.out.println("Exiting system...");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }

        }

    }
}
