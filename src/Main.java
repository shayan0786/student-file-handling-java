import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Student> list = SaveStudent.loadFromFile();
        while (true) {
            System.out.println("\n---- MENU ----");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Save & Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    sc.nextLine(); 

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();

                    list.add(new Student(id, name, marks));

                    System.out.println("Student Added!");
                    break;

                case 2:
                    if (list.isEmpty()) {
                        System.out.println("No Students Found!");
                    } else {
                        System.out.println("Student List:");
                        for (Student s : list) {
                            System.out.println(s);
                        }
                    }
                    break;

                case 3:
                    SaveStudent.saveToFile(list);
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
