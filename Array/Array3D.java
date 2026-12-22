
package Array;
public class Array3D {
    public static void main(String[] args) {
        int nums[][][]=new int[3][4][2];//3 rows and 4 columns and 2 depth
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<4;j++)
            {
                for(int k=0;k<2;k++)
                {
                    nums[i][j][k]=(int)(Math.random() * 10);//random gives double value between 0 and 1 so multiply by 10 to remove decimal and convert to int
                }
            }
        }
        for(int i=0;i<nums.length;i++)
        {
            for(int j=0;j<nums[i].length;j++)
            {
                for(int k=0;k<nums[i][j].length;k++)
                {
                    System.out.print(nums[i][j][k]+" ");
                }
                System.out.println();
            }
            System.out.println();
        }
    
    
    System.out.println("Enhanced for loop");
    for (int n[][]:nums)    
    {
        for(int m[]:n)
        {
            for(int o:m)
            {
                System.out.print(o+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
    System.out.println(nums[2][0][1]);
}   
}