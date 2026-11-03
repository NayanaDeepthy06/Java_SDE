
/* 
class A extends Object{
public A(){
    // super(); when we mention super here we calling the constructor of the object class 
    System.out.println(" in A");
}
public A(int n){
    // super();
    System.out.println("in A int");
}
}
class B extends A{
    public B(){
        // super();  
        System.out.println(" in B");
    }
    public B(int n){
        super(n);
        System.out.println("in B int ");
    }

}
// super() means call the constructor of the super class that is the parent class 
// every constructor in java has a method by default that is super() which is used to call the constructor of the parent class even though we dont mentiion that methos will alwyays execute 
// if u want to pass  parameterized constructor then expicitly mention the arguments in the super method calling 
public class Super {
    public static void main(String[] args){
        // here it will call the constructor of subclass and super class both by default 
        // B obj = new B(); // whenever we creates the object it will call the constructor of the class 
           B obj = new B(5);
    }
}*/


/* now the question is what is super class of A->> the answer is 
every class in java extends the object class eventhough we dont mention it happens by default

so here B class extends A and A class extends the Object class so the super of class A represents the constructor of the object class 
*/ 


// here now the question is with the one object can i execute both the constructors 
// yes we can do that with the help of this(); -->> this is will execute the constructor of the same class 
// lets see that implemenation below here 
class A extends Object{
public A(){
    // super(); when we mention super here we calling the constructor of the object class 
    System.out.println(" in A");
}
public A(int n){
    // super();
    System.out.println("in A int");
}
}
class B extends A{
    public B(){
        // super();  
        System.out.println(" in B");
    }
    public B(int n){
        this();  // this will execute the constructor of the same class 
        System.out.println("in B int ");
    }

}

public class Super {
    public static void main(String[] args){
        // here it will call the constructor of subclass and super class both by default 
        // B obj = new B(); // whenever we creates the object it will call the constructor of the class 
           B obj = new B(5);
    }
}