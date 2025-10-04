import java.util.Scanner;
class StudentInfo {
    int rollno;
    String name;
    String stdClass;
    double percentage;
    public StudentInfo(int rollno, String name, String stdClass, double percentage) {
        this.rollno = rollno;
        this.name = name;
        this.stdClass = stdClass;
        this.percentage = percentage;
    }
    public void display() {
        System.out.println("\n--- Student Information ---");
        System.out.println("Roll No   : " + rollno);
        System.out.println("Name      : " + name);
        System.out.println("Class     : " + stdClass);
        System.out.println("Percentage: " + percentage + "%");
    }
}
public class s102{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); 

        StudentInfo[] students = new StudentInfo[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Student " + (i + 1));

            System.out.print("Roll No: ");
            int rollno = sc.nextInt();
            sc.nextLine(); 

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Class: ");
            String stdClass = sc.nextLine();

            int total = 0;
            System.out.println("Enter marks of 6 subjects:");
            for (int j = 0; j < 6; j++) {
                System.out.print("Subject " + (j + 1) + ": ");
                total += sc.nextInt();
            }

            double percentage = total / 6.0;
            students[i] = new StudentInfo(rollno, name, stdClass, percentage);
        }
        System.out.println("\n========= All Students =========");
        for (StudentInfo s : students) {
            s.display();
        }

        sc.close();
    }
}
