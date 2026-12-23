public class Armstrongnumber {
    public static void main(String[] args)
    {
        int n=153;
        int rem=0;
        int sum=0;
        int temp=n;
        while(n>0)
        {
            rem=n%10;
            sum=sum+(rem*rem*rem);
            n=n/10;
        }
        if(sum==temp)
        {
            System.out.println(temp+" is an Armstrong number");
        }
        else
        {
            System.out.println(temp+" is not an Armstrong number");
        }

    }
}
