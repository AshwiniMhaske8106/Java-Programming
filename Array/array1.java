package Array;

public class array1 {
    public static void main(String[] args) {
        int nums[]=new int[5];// before assigning values are zero
        nums[0]=10; 
        nums[1]=20;
        nums[2]=30;         
        nums[3]=40;
        nums[4]=50;
        System.out.println(nums[0]);
        for(int i=0;i<nums.length;i++)
        {
            System.out.println(nums[i]);
        }
        
    }
}
