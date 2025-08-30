package iuh.fit.httt;
import java.util.Scanner;

public class TestCourse {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Khởi tạo danh sách course với capacity ban đầu = 10
        CourseList list = new CourseList(10);

        // Thêm vài course mẫu
        list.add(new Course("IT101", "Object Oriented Programming", 3, "Information Technology"));
        list.add(new Course("IT102", "Programming Techniques", 4, "Information Technology"));
        list.add(new Course("IT103", "Database Systems", 3, "Information Technology"));
        list.add(new Course("BUS201", "Environment and Human", 2, "Tourism Faculty"));
        list.add(new Course("MA101", "Advanced Mathematics 2", 3, "Basic Science Faculty"));
        list.add(new Course("MA102", "Advanced Mathematics 1", 3, "Basic Science Faculty"));

        while (true) {
            // In menu
            System.out.println("===== MENU =====");
            System.out.println("1. Show course list");
            System.out.println("2. Add a course");
            System.out.println("3. Delete a course by ID");
            System.out.println("4. Search a course by ID");
            System.out.println("5. Find courses with the highest credit");
            System.out.println("6. Search courses by department");
            System.out.println("7. Search courses by title (partial match)");
            System.out.println("8. Find department with the most courses");
            System.out.println("9. Sort courses by title");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    printCourses(list.getAll());
                    break;
                case 2:
                    System.out.print("Enter course id: ");
                    String id = sc.nextLine();
                    System.out.print("Enter course title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter credit: ");
                    int credit = Integer.parseInt(sc.nextLine());
                    System.out.print("Enter department: ");
                    String dept = sc.nextLine();
                    try {
                        list.add(new Course(id, title, credit, dept));
                        System.out.println("Added successfully!");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 3:
                    System.out.print("Enter course id to delete: ");
                    id = sc.nextLine();
                    try {
                        list.remove(id);
                        System.out.println("Removed successfully!");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 4:
                    System.out.print("Enter course id to search: ");
                    id = sc.nextLine();
                    Course c = list.findById(id);
                    if (c == null) System.out.println("Not found.");
                    else printCourses(new Course[]{c});
                    break;
                case 5:
                    Course[] maxCredit = list.findMaxCreditCourses();
                    printCourses(maxCredit);
                    break;
                case 6:
                    System.out.print("Enter department: ");
                    dept = sc.nextLine();
                    Course[] byDept = list.findByDepartment(dept);
                    printCourses(byDept);
                    break;
                case 7:
                    System.out.print("Enter keyword in title: ");
                    String kw = sc.nextLine();
                    Course[] byTitle = list.findByTitleLike(kw);
                    printCourses(byTitle);
                    break;
                case 8:
                    String[] deps = list.findDepartmentsWithMostCourses();
                    if (deps.length == 0) {
                        System.out.println("(empty)");
                    } else {
                        System.out.print("Department(s): ");
                        for (int i = 0; i < deps.length; i++) {
                            if (i > 0) System.out.print(", ");
                            System.out.print(deps[i]);
                        }
                        System.out.println();
                    }
                    break;
                case 9:
                    Course[] sorted = list.sortByTitle();
                    printCourses(sorted);
                    break;
                case 0:
                    System.out.println("Bye!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
            System.out.println();
        }
    }

    // Hàm in bảng kết quả
    private static void printCourses(Course[] arr) {
        if (arr == null || arr.length == 0) {
            System.out.println("(empty)");
            return;
        }
        System.out.printf("%-25s %-30s %-10s %-6s%n", "Department", "Title", "ID", "Credit");
        for (Course c : arr) {
            System.out.printf("%-25s %-30s %-10s %-6d%n",
                    c.getDepartment(), c.getTitle(), c.getId(), c.getCredit());
        }
    }
}
