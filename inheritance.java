class School{ // parent class or the super class 
        private String name;
        School(){
           name = "Techno";
        }
        void printSchoolName(){
            System.out.println("School name is :"+name);
        }
    }
//  so we know that studnet is the part of the scohol    
// Student class is the subclass or the child class
class Student extends School {  // here it means that student will inherit or take all the behaviour and properties of the school // with the help of this we dont need to create the object for the school class 
    private String name;  // in multilevel inheritance this class becomes the middle or intrermediary  class 
    Student(String name){
        this.name = name;
    }
    void printStudentname(){
        System.out.println("Student name : "+ name);
    }
} 

// so here lets see the multilevel inheritance 
// in mutilevel inheritance this becomes the child class 
class Parent extends Student{
    private String name;
    Parent(String name, String studentName){
        super(studentName);// it will call the constructor of the parent class that is the Student class
        this.name  = name;

    }
    void printParentName(){
        System.out.println("Parent name : "+ name);
    }

}


// heierarchial inheritance 
// in heierarchial inheritance we have one parent class and multiple child classes
class Teacher extends School{
    private String name;
    private String subjectName;
    Teacher(String name, String subjectName){
        this.name = name;
        this.subjectName = subjectName;

    }
    void printTeacherInfo(){
        System.out.println("Teacher name : "+ name);
        System.out.println("SUbject name : "+ subjectName);
    }
}

public class inheritance {
    public static void main(String[] args) {
        // // School school = new School();
        // Student student = new Student("RND");
        // student.printStudentname();
        // // school.printSchoolName();
        // student.printSchoolName();

        // multilevel inheritance  
        // Parent parent = new Parent("Mom","RND"); 
        // parent.printParentName();
        // parent.printStudentname();
        // parent.printSchoolName();
    // here the parent is extending student and the student is extending the school 
    
    // heirarchial inheritance 
    Student student = new Student("rani");
    Teacher teacher = new Teacher("Ram","MAths");
    student.printStudentname();
    teacher.printSchoolName();
    teacher.printTeacherInfo();

}
}
