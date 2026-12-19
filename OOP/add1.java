 
class Calculator
{
    int num=5;
    public int add(int a,int b)
    {
       // System.out.println("The value of num is : "+num);

       return a+b; 
    }

}
public class add1{
    public static void main(String[] args) {
       int data=10;
       Calculator c=new Calculator();
       Calculator c1=new Calculator();
         int result=c.add(3,4);
         System.out.println(" sum r : "+result);
        int result1=c1.add(5,6);
        System.out.println(" sum r1 : "+result1);
        System.out.println(c.num);
        System.out.println(c1.num);

    }
}

