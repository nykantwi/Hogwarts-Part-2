package hogwarts.test;

import hogwarts.data.Course;
import hogwarts.data.House;
import hogwarts.data.Student;
import hogwarts.data.Teacher;

public class Test {
    public static void main(String[] args) {
        House h1 = new House("Slytherin");
        House h2 = new House("Gryffindor");
        House h3 = new House("Ravenclaw ");
        House h4 = new House("HufflePuff");

        Teacher t1 = new Teacher("Severus Snape",h1,50);

        Student s1 = new Student("Harry Potter",h2,23);
        Student s2 = new Student("Ronald Weasley",h2,45);
        Student s3 = new Student("Hermione Granger",h2,22);

        Course potions = new Course("Potions",t1);
        potions.addStudent(s1);
        potions.addStudent(s2);
        potions.addStudent(s3);

        // mening er den skal print adressenren...
        System.out.println("Course: " + potions.getName());
        System.out.println(" with teacher " + potions.getTeacher());
        System.out.println(" has the following students: ");
        System.out.println(potions.getStudents());


    }

}
