package hogwarts.app;
import hogwarts.app.ui.TextUI;
import hogwarts.data.House;
import hogwarts.data.Student;
import hogwarts.data.Teacher;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class App {
    Scanner scan = new Scanner(System.in);
    ArrayList<Student> students = new ArrayList<>();
    ArrayList<Teacher> teachers = new ArrayList<>();

    TextUI text1 = new TextUI();
    TextUI text2 = new TextUI();
    TextUI text3 = new TextUI();

    public void start() {
        loadStudents();
     showMenu();
    }

        private void loadStudents(){
            House h1 = new House("Slytherin");
            House h2 = new House("Gryffindor");
            House h3 = new House("Ravenclaw ");
            House h4 = new House("HufflePuff");

            // Sætter vores File og Scaner objekt i en try catch for at håndtere en fejl jeg får når jeh skrier min Scanner objekt
            try {
                File file = new File("students.csv");
                Scanner scanner = new Scanner(file);
                scanner.useDelimiter("[;\r\n]+");
                System.out.println("Indhold af filen: " + file.getName());

               String header = scanner.nextLine(); //Skipper alle header
                // Read each line and print
                while (scanner.hasNextLine()) {
                    String line = scanner.nextLine();
                    System.out.println(line);
                }

                scanner.close();
            } catch (FileNotFoundException e) {
                System.out.println("Filen 'students.csv' blev ikke fundet. Sørg for, at den ligger i projektmappen.");
            }

            students.add(new Student( "Harry Potter",h2,23));
            students.add( new Student("Ronald Weasley",h2,45));
            students.add( new Student("Hermione Granger",h2,22));
            teachers.add(new Teacher( "Severus Snape",h1,50));
        }

        private void showMenu() {
        // choice = -1 da det ikk virker hvis vi sætter choice = 0,1
            // fordi vi har har bedt brugeren om at choose inden vores loop starter

        int choice = -1;
        while(choice != 0 ){
        // Printer meneut (/n) så det starter på en ny linje hver gange loopet starter
            System.out.println("\n-- MENU --");
            System.out.println("1)List all students");
            System.out.println("2) Create new Student");
            System.out.println("0) Exit Application");

        // nu tager brugerens valg
            choice = scan.nextInt();
            scan.nextLine();

        //if cases til at print brugerens valg
            if(choice == 1) {
                listAllStudents();
                break;
            }    else if  (choice == 2) {
                createNewStudent();

            }    else if (choice == 0) {
                System.out.println("Closing Application...");
                break;
            }   else if (choice > 2){
                System.out.println("Invalid choice please choose between 1 and 2 or 0");
            }
        }

        }

        private void listAllStudents() {
        System.out.println("There are 4 students in the system");
        System.out.println("================================================");
        for (Student s : students) {
            System.out.println(s.getName() + " - " + " age " + s.getAge() + " - " + " house: " + s.getHouse());
        }
        for(Teacher t : teachers){
            System.out.println(t.getName() + " - " + " age " + t.getAge() + " - " + " house: " + t.getHouse());
        }
        System.out.println("================================================");
        }

        private void createNewStudent() {
         System.out.println("Enter student name: ");
            String studentName = scan.nextLine();

            System.out.println("Age: ");
            int studentAge = scan.nextInt();
            scan.nextLine();

            System.out.println("House: ");
            String studentHouse = scan.nextLine();
            System.out.println("New Student: " + studentName + " - " + " age " + studentAge + " - " + " house: " + studentHouse);
            // tilføjer new student
            Student newStudent = new Student(studentName, studentAge, studentHouse);
            students.add(newStudent);
        }
    }


