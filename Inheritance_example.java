
class Product{
   private String name;
   private String category;
   private double price;

     Product(String name,String category,double price) {
        this.name = name;
        this.category = category;
        this.price = price;

    }
    public void displaydetails(){
        System.out.println(" Name : "+name);
        System.out.println(" Price : "+price);
        System.out.println(" Category : "+category);

    }
   
}
class Electronics extends Product{
    private int warrantyperiodInYears;
    private String brand;

     Electronics(int warrantyperiodInYears,String brand,String name, double price) {
        super(name,"Electronics",price);
        this.warrantyperiodInYears = warrantyperiodInYears;
        this.brand = brand;
    }
    public void displaydetails(){
        super.displaydetails();
        System.out.println(" warranty is "+warrantyperiodInYears);
        System.out.println("brand is :"+brand);
    }


    
}

class Tshirt extends Product{
    private String color;
    private String size;

    Tshirt(String name, String color, String size, double price) {
        super(name, "Tshirt", price);
        this.size = size;
        this.color = color;
    }
    public void displaydetails(){
       System.out.println(" Color is "+color);
       System.out.println("Size is : "+size);

    }
    

}

public class Inheritance_example {
    public static void main(String[] args) {
        Electronics electronics = new Electronics( 12, "SONY", "TV", 120000);
        electronics.displaydetails();
    }
}
