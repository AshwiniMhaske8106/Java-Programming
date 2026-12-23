package String;
 class Mobile
 {
    String brand;
    int price;
    static String name;

    public void show()
    {
        System.out.println(brand+" :"+price+" : "+name);
    }

    static
    {
        name="smartphone";
        System.out.println("static block is invoked");// static block is invoked only once when class is loaded
    }

    public Mobile()
    {   
        brand="";
        price=1000;    
        System.out.println("constructor is invoked");// constructor is invoked every time when object is created
    }

 }

public class StaticBlock {
    public static void main(String[] args) {
Mobile obj1=new Mobile();
obj1.brand="Apple";
obj1.price=20000;
Mobile.name="phone"; // static variable can be accessed by class name
 
Mobile obj2=new Mobile();
 

obj1.show();
obj2.show();

    }

 
}
