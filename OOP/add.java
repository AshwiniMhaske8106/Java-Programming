
class Calculator
{
    public int add(int a,int b)
    {
       int r=a+b;
       return r; 
    }

}
public class add {
    public static void main(String[] args) {
       int num1=4;
       int num2=5;
       Calculator c=new Calculator();
         int result=c.add(num1,num2);
         System.out.println("The sum is : "+result);
        
    }
}
