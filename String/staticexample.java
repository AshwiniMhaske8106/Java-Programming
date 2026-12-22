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
 }

public class staticexample {
    public static void main(String[] args) {
Mobile obj1=new Mobile();
obj1.brand="Samsung";
obj1.price=20000;
Mobile.name="smartphone"; // static variable can be accessed by class name
 
Mobile obj2=new Mobile();
obj2.brand="Apple"; 
obj2.price=30000;
Mobile.name="smartphone"; 

obj1.show();
obj2.show();

Mobile.name="phone";
obj1.show();
obj2.show();
    }

}
