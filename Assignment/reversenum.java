public class reversenum {
 public static void main(String[] args) {
    int num=987;
    int rev=0;
    int org=num;
    while(num>0)
    {
        int rem=num%10;
        rev=rev*10+rem;
        num=num/10;
    }
    System.out.println("Reverse of "+org+" is "+rev);


 }

}
