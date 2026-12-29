public class Constructor_chaining {
    String name;
    int salary;

  
    Constructor_chaining(String name,int salary){
        this.name = name;
        this.salary = salary;
    }
      // default constructor 
    Constructor_chaining(){
        this("UNKNOWN",0);
    }

    Constructor_chaining(String name){
        this(name,0);
    }
     Constructor_chaining(int salary){
        this("unknown name",salary);
     }

     public static void main(String[] args) {
         Constructor_chaining obj = new Constructor_chaining(1200000);
         System.out.printf("the name is : %s the salary is :%d ",obj.name,obj.salary);
     }

}

/*
 
Constructor chaining is a technique where one constructor of a class calls another constructor of the same class to reuse initialization logic. Instead of repeating common initialization code inside multiple constructors, one constructor delegates the task to another.
This improves code reuse, maintainability, and consistency.

Note: In Java, constructor chaining is achieved using the this() keyword to call another constructor in the same class.


*/