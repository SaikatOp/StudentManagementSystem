import java.util.*;

public class Main {

    public static void main(String[] args) {

        List<Student> studentList = new ArrayList<>();
        Set<Integer> studentIds = new HashSet<>();
        Map<Integer, Student> studentMap = new HashMap<>();

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    if (studentIds.contains(id)) {
                        System.out.println("ID already exists!");
                        break;
                    }

                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    Student s = new Student(id, name, age);

                    studentList.add(s);
                    studentIds.add(id);
                    studentMap.put(id, s);

                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    if (studentList.isEmpty()) {
                        System.out.println("No students found.");
                    } else {
                        for (Student st : studentList) {
                            System.out.println("ID: " + st.id + ", Name: " + st.name +", Age: " + st.age);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter ID to search: ");
                    int searchId = sc.nextInt();

                    Student found = studentMap.get(searchId);

                    if (found != null) {
                        System.out.println("Student Found:");
                        System.out.println("Name: " + found.name + ", Age: " + found.age);
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter ID to delete: ");
                    int deleteId = sc.nextInt();

                    Student removed = studentMap.remove(deleteId);

                    if (removed != null) {
                        studentList.remove(removed);
                        studentIds.remove(deleteId);
                        System.out.println("Student deleted successfully!");
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 5:
                    System.out.println("Thank you! Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
