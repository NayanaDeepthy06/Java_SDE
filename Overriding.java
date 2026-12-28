class School{
    private String name;
    School(){
        name = "ABC School";
    }
    School(String name){
        this.name = name;
    }
    void printSchoolName(){
        System.out.println("School name :"+name);
    }
    void demo(){
        System.out.println("demo of the school");
    }
    // example of methodOverloading 
    void demo(int age){
        System.out.println("school age is : "+ age);
    }
}

class Student extends School{
    private String name;
    Student(String name){
        super("Techno"); // here i want explicitly mention the school name from the student class constructor then i cn do in this way 
        this.name = name;
    }
    void printStudentName(){
        System.out.println("Student name :"+name);

    }
    @Override  // this is the annonation which specifically represents that the method is overriden -->> that means im not using parent class methods implementation or businesss logic IM writing my own implementation here 
    void demo(){
        super.demo(); // if i want to implement the parent class demo implementation then i can use the super -->> it calls the super class demo implemetation 
        System.out.println("demo by the student "); // here i created the demo method again beacuse i didnt like the business logic of demo method present in the School class so i created my own version of demo method in Student class this is nothing but overriding 
    }

    /*  access specifier has to be same  , return type has to be same
        the function name has to be same, the number of parameters of the method has to be same 
        and the type of parameters has to be same  then only it is said to be method overriding 
    */

    /* Method Overloading - when ever we have same function name,and the number of parameters 
    and the type of parameters are the differentiators that is when we will be saying that its method overloading    */

}

public class Overriding {
    public static void main(String[] args) {
        Student student = new Student("RND");
        student.printStudentName();
        student.demo();
        student.printSchoolName();
        student.demo(5000);
    }
}
// remember we cannot extend multiple classes in java 
// exmaple class A extends B,C this is not possible in java ->> we can only have one parent class 
// multiple inheritance is not allowed in java 

