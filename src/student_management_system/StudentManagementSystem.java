package student_management_system;

import java.util.HashMap;
import java.util.Scanner;

public class StudentManagementSystem
{

    private HashMap<Integer, Student> students= new HashMap<>();
    private Scanner sc=new Scanner(System.in);

     public void addstudent()
     {
         System.out.println("Enter ID:");
         int id=sc.nextInt();
         sc.nextLine();

         if(students.containsKey(id))
         {
             System.out.println("Student with this ID already exists!");
             return;
         }

         System.out.println("Enter Name:");
         String name=sc.nextLine();

         System.out.println("Enter age:");
         int age= sc.nextInt();
         sc.nextLine();

         System.out.println("Enter marks:");
         double marks= sc.nextDouble();
         sc.nextLine();

         System.out.println("Enter Course:");
         String course=sc.nextLine();

         Student student=new Student(id,name,age,marks,course);
         students.put(id,student);

         System.out.println("Student added successfully");
     }

     public void viewAllStudent()
     {
        if(students.isEmpty())
        {
            System.out.println("No students found");
        }
        else
        {
            for(Student s: students.values())
            {
                System.out.println(s);
            }
        }
     }

     public void searchById()
     {
         System.out.println("Enter the Id:");
         int searchId=sc.nextInt();

         if(students.containsKey(searchId))
         {
             System.out.println(students.get(searchId));
         }
         else
         {
             System.out.println("Student not found");
         }
     }

     public void updateStudent()
     {

         System.out.println("Enter the Id:");
         int searchId=sc.nextInt();
         sc.nextLine();

         Student std=students.get(searchId);

         if(std !=null)
         {
             System.out.println("Enter New Name:");
             String name = sc.nextLine();

             System.out.println("Enter New Age:");
             int age = sc.nextInt();
             sc.nextLine();

             System.out.println("Enter New Marks:");
             double marks = sc.nextDouble();
             sc.nextLine();

             System.out.println("Enter New Course:");
             String course = sc.nextLine();

             std.setName(name);
             std.setAge(age);
             std.setMarks(marks);
             std.setCourse(course);

             System.out.println("System updated successfully!");

         }
         else
         {
             System.out.println("Not Found");
         }
     }

     public void deleteStudent()
     {
         System.out.println("Enter student Id:");
         int stdId= sc.nextInt();
         sc.nextLine();

         if(students.containsKey(stdId))
         {
             students.remove(stdId);
             System.out.println("Student Deleted Successfully!");
         }
         else {
             System.out.println("Not Found");
         }

     }

     public void showMenu()
     {
         System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
         System.out.println("1. Add Student");
         System.out.println("2. View All Students");
         System.out.println("3. Search Student");
         System.out.println("4. Update Student");
         System.out.println("5. Delete Student");
         System.out.println("6. Exit");
         System.out.print("Enter your choice: ");
     }

    public static void main(String[] args)
    {
        StudentManagementSystem std=new StudentManagementSystem();
        Scanner sc=new Scanner(System.in);

        while(true)
        {
            std.showMenu();
            int ch=sc.nextInt();

            switch (ch)
            {
                case 1: std.addstudent();
                break;

                case 2: std.viewAllStudent();
                break;

                case 3: std.searchById();
                break;

                case 4: std.updateStudent();
                break;

                case 5: std.deleteStudent();
                break;

                case 6:
                    System.out.println("Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
                    System.out.println("Please Enter valid choice......");
            }
        }
    }
}
