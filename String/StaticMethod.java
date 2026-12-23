 package String;
 class Mobile
 {
    String brand;
    int price;
    static String name;

    static
    {
        name="phone";
        System.out.println("static block is invoked");// static block is invoked only once when class is loaded
    }

    public void show()
    {
        System.out.println(brand+" :"+price+" : "+name);
    }

    public static void show1()  // static method can be accessed by class name
    {
        System.out.println("static method is invoked");
        System.out.println(name); // non static variable cannot be accessed in static method
    }

    public static void show2( Mobile obj)// object reference can be passed to static method
    {
        System.out.println("static method is invoked");
        System.out.println(obj.brand+" :"+obj.price+" : "+name);//to access non static variable we need to use object reference
    }
 }

public class StaticMethod {
    public static void main(String[] args) {
Mobile obj1=new Mobile();
obj1.brand="Samsung";
obj1.price=20000;
Mobile.name="phone"; // static variable can be accessed by class name
 
Mobile obj2=new Mobile();
obj2.brand="Apple"; 
obj2.price=30000;
Mobile.name="smartphone"; 

obj1.show();
obj2.show();
Mobile.show1(); // static method can be accessed by class name
Mobile.show2(obj1); // object reference can be passed to static method

    }

}
