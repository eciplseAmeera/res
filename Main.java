import java.lang.classfile.Superclass;
import java.util.Scanner;
//parent class
class Person{
    //create class variables 
    String name;
    int age;
    //constructor-assigns the variables to the class 
    Person(String name,int age){
        this.name=name;
        this.age=age;
    }
    //methods-used to perform specific tasks 
    void displayinfo(){
        //display details 
        System.out.println("Name:"+name);
        System.out.println("Age:"+age);
    }
}
//child class
class Student extends Person{
    int ID;
    String Course;
    //constructor
    Student(String name,int age,int ID, String Course ){
        super(name, age);
        this.ID=ID;
        this.Course=Course;
    }
    //method display all the info
    void displayalldetails(){
        displayinfo();//display age and name
        System.out.println("Student ID:"+ID);
        System.out.println("Course:"+Course);
    }
}
//main class is used to run thr program 
public class Main {
    //main method
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter student name:");
        String name=input.nextLine();
        System.out.println("Enter student age:");
        int age=input.nextInt();
        System.out.println("student ID:");
        int id=input.nextInt();
        input.nextLine();
        System.out.println("Enter student course:");
        String course=input.nextLine();
        //object used to run class 
        Student st=new Student(name, age, id, course);
        System.out.println("Student info:");
        st.displayalldetails();
        input.close();
    }
}   