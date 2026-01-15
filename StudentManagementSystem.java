import java.util.*;

class Student {
    private int id;
    private String name;
    private String course;
    private double marks;

    public Student(int id, String name, String course, double marks) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student student = (Student) o;
        return id == student.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return id + " " + name + " " + course + " " + marks;
    }
}

public class StudentManagementSystem {
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1.Add Student\n2.Display Students\n3.Search Student\n4.Update Marks\n5.Remove Student\n6.Sort by Marks\n7.Exit");
            try {
                int choice = sc.nextInt();
                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> displayStudents();
                    case 3 -> searchStudent();
                    case 4 -> updateMarks();
                    case 5 -> removeStudent();
                    case 6 -> sortStudents();
                    case 7 -> System.exit(0);
                    default -> System.out.println("Invalid choice");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input");
                sc.next();
            }
        }
    }

    static void addStudent() {
        try {
            System.out.print("ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Course: ");
            String course = sc.nextLine();
            System.out.print("Marks: ");
            double marks = sc.nextDouble();

            Student s = new Student(id, name, course, marks);
            if (students.contains(s)) {
                System.out.println("Student already exists");
            } else {
                students.add(s);
                System.out.println("Student added");
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid input");
            sc.next();
        }
    }

    static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found");
        } else {
            for (Student s : students) {
                System.out.println(s);
            }
        }
    }

    static void searchStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        for (Student s : students) {
            if (s.getId() == id) {
                System.out.println(s);
                return;
            }
        }
        System.out.println("Student not found");
    }

    static void updateMarks() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        for (Student s : students) {
            if (s.getId() == id) {
                System.out.print("New Marks: ");
                double marks = sc.nextDouble();
                s.setMarks(marks);
                System.out.println("Marks updated");
                return;
            }
        }
        System.out.println("Student not found");
    }

    static void removeStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        Iterator<Student> it = students.iterator();
        while (it.hasNext()) {
            if (it.next().getId() == id) {
                it.remove();
                System.out.println("Student removed");
                return;
            }
        }
        System.out.println("Student not found");
    }

    static void sortStudents() {
        students.sort(Comparator.comparingDouble(Student::getMarks));
        System.out.println("Sorted by marks");
    }
}
