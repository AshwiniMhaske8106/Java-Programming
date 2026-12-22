package Array;
public class MDArray {
public static void main(String[] args) {
    int nums[][]=new int[3][4];//3 rows and 4 columns


    for(int i=0;i<3;i++)
    {
        for(int j=0;j<4;j++)
        {
            nums[i][j]=(int)(Math.random() * 10);//random gives double value between 0 and 1 so multiply by 10 to remove decimal and convert to int
        }
    }
    for(int i=0;i<3;i++)
    {
        for(int j=0;j<4;j++)
        {
    
            System.out.print(nums[i][j]+" ");
        }
        System.out.println();
    }

    System.out.println("Enhanced for loop");
    for (int n[]:nums) 
 {
 for(int m:n)
 {
 System.out.print(m+" ");
 }
 System.out.println();
 }
}
}
