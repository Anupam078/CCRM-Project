package edu.ccrm.cli;

import edu.ccrm.domain.Course;
import edu.ccrm.domain.Enrollment;
import edu.ccrm.domain.Student;
import edu.ccrm.io.FileService; 
import edu.ccrm.service.CourseService;
import edu.ccrm.service.EnrollmentService;
import edu.ccrm.service.StudentService;
import java.util.Scanner;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;


public class App {

    public static void main(String[] args) {
        System.out.println("--- CCRM Application ---");

        CourseService courseService = new CourseService();
        StudentService studentService = new StudentService();
        Scanner scanner = new Scanner(System.in);
        EnrollmentService enrollmentService = new EnrollmentService(); 
FileService fileService = new FileService();
List<Student> loadedStudents = fileService.importStudentsFromCSV("students.csv");
    studentService.loadStudents(loadedStudents);

        while (true) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Manage Students");
            System.out.println("2. Manage Courses");
            System.out.println("3. Manage Enrollments");
            System.out.println("4. File Operations"); 
            System.out.println("5. Exit Application");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    manageStudents(studentService, scanner);
                    break;
                case 2:
                    manageCourses(courseService, scanner);
                    break;
                case 3:
                    manageEnrollments(enrollmentService, studentService, courseService, scanner);
                    break;
                case 4:
                    manageFileOperations(fileService, studentService, courseService, scanner);
                    break;
                case 5:
                    System.out.println("Exiting application. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }


    private static void manageStudents(StudentService studentService, Scanner scanner) {

        while (true) {

            System.out.println("\n--- Student Management ---");

            System.out.println("1. Add a New Student");

            System.out.println("2. List All Students");

            System.out.println("4. Find a Student by ID");

            System.out.println("5. Update a Student");

            System.out.println("6. Deactivate a Student");

            System.out.println("7. Back to Main Menu");

            System.out.print("Enter your choice: ");



            int choice = scanner.nextInt();

            scanner.nextLine(); 



            switch (choice) {

                case 1: 

                    System.out.print("Enter Student ID (long): ");

                    long id = scanner.nextLong();

                    scanner.nextLine();

                    System.out.print("Enter Full Name: ");

                    String name = scanner.nextLine();

                    System.out.print("Enter Registration Number: ");

                    String regNo = scanner.nextLine();

                    System.out.print("Enter Email: ");

                    String email = scanner.nextLine();



                    Student newStudent = new Student();

                    newStudent.setId(id);

                    newStudent.setFullName(name);

                    newStudent.setRegNo(regNo);

                    newStudent.setEmail(email);

                    newStudent.setStatus("Active");

                    studentService.addStudent(newStudent);

                    break;



                case 2: 

                    List<Student> students = studentService.getAllStudents();

                    System.out.println("\n--- All Students ---");

                    for (Student s : students) {

                        System.out.println(s);

                    }

                    break;
                
case 3: 
    System.out.print("Enter search query (name): ");
    String query = scanner.nextLine();
    List<Student> results = studentService.searchStudentsByName(query);
    System.out.println("\n--- Search Results ---");
    results.forEach(System.out::println);
    break;


                case 4:

                    System.out.print("Enter Student ID to find: ");

                    long findId = scanner.nextLong();

                    scanner.nextLine();

                    Student foundStudent = studentService.findStudentById(findId);

                    if (foundStudent != null) {

                        System.out.println("Found: " + foundStudent);

                    } else {

                        System.out.println("Student with ID " + findId + " not found.");

                    }

                    break;



                case 5:

                    System.out.print("Enter Student ID to update: ");

                    long updateId = scanner.nextLong();

                    scanner.nextLine();

                    System.out.print("Enter new Full Name: ");

                    String newName = scanner.nextLine();

                    System.out.print("Enter new Email: ");

                    String newEmail = scanner.nextLine();

                    

                    boolean updated = studentService.updateStudent(updateId, newName, newEmail);

                    if (!updated) {

                        System.out.println("Student with ID " + updateId + " not found.");

                    }

                    break;

                

                case 6: 

                    System.out.print("Enter Student ID to deactivate: ");

                    long deactivateId = scanner.nextLong();

                    scanner.nextLine();

                    boolean deactivated = studentService.deactivateStudent(deactivateId);

                    if (!deactivated) {

                        System.out.println("Student with ID " + deactivateId + " not found.");

                    }

                    break;



                case 7:

                    return;



                default:

                    System.out.println("Invalid choice. Please try again.");

                    break;

            }

        }

    }


   
    private static void manageCourses(CourseService courseService, Scanner scanner) {
        while (true) {
            System.out.println("\n--- Course Management ---");
            System.out.println("1. Add a New Course");
            System.out.println("2. List All Courses");
            System.out.println("3. Back to Main Menu");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    
                    System.out.print("Enter Course Code (e.g., CS101): ");
                    String code = scanner.nextLine();

                    System.out.print("Enter Course Title: ");
                    String title = scanner.nextLine();

                    System.out.print("Enter Credits (int): ");
                    int credits = scanner.nextInt();
                    scanner.nextLine(); 

                    
Course newCourse = new Course.Builder(code, title)
                            .credit(credits)
                            .build();

courseService.addCourse(newCourse);
                    break;

                case 2:
                    
                    List<Course> courses = courseService.getAllCourses();
                    System.out.println("\n--- All Courses ---");
                    for (Course c : courses) {
                        System.out.println(c); 
                    }
                    break;

                case 3:
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }

    private static void manageEnrollments(EnrollmentService enrollmentService, StudentService studentService, CourseService courseService, Scanner scanner) {
        while (true) {
            System.out.println("\n--- Enrollment Management ---");
            System.out.println("1. Enroll Student in a Course");
            System.out.println("2. List All Enrollments");
            System.out.println("3. Back to Main Menu");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("\n--- Available Students ---");
                    studentService.getAllStudents().forEach(System.out::println);
                    System.out.print("Enter the ID of the student to enroll: ");
                    long studentId = scanner.nextLong();
                    scanner.nextLine();

                    System.out.println("\n--- Available Courses ---");
                    courseService.getAllCourses().forEach(System.out::println);
                    System.out.print("Enter the Code of the course to enroll in: ");
                    String courseCode = scanner.nextLine();

                    
                    Student student = studentService.findStudentById(studentId);
                    Course course = courseService.findCourseByCode(courseCode);

                   
                    if (student != null && course != null) {
                        enrollmentService.enrollStudent(student, course);
                    } else {
                        System.out.println("Error: Invalid Student ID or Course Code.");
                    }
                    break;

                case 2:
                    System.out.println("\n--- All Enrollments ---");
                    enrollmentService.getAllEnrollments().forEach(System.out::println);
                    break;

                case 3:
                    return; 

                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }
  
    private static void manageFileOperations(FileService fileService, StudentService studentService, CourseService courseService, Scanner scanner) {
        while(true) { 
            System.out.println("\n--- File Operations ---");
            System.out.println("1. Export All Students to CSV");
            System.out.println("2. Backup Data Files");
            System.out.println("3. Show Total Backup Size");
            System.out.println("4. Back to Main Menu");
            System.out.print("Enter your choice: ");
    
            int choice = scanner.nextInt();
            scanner.nextLine();
    
            switch (choice) {
                case 1:
                    fileService.exportStudentsToCSV(studentService.getAllStudents(), "students.csv");
                    break;
                case 2:
                    fileService.backupDataFiles();
                    break;
                case 3:
                    Path backupPath = Paths.get("backups");
                    long totalSize = fileService.calculateDirectorySize(backupPath);
                    System.out.printf("Total size of all backups: %.2f KB\n", totalSize / 1024.0);
                    break;
                case 4:
                    return; 
                default:
                    System.out.println("Invalid choice.");
                    break;
            }
        }
    }
}