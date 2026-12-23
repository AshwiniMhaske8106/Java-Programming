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

public class loadclass {
    public static void main(String[] args) throws ClassNotFoundException {
        Class.forName("String.Mobile"); // load class Mobile

    }
}
