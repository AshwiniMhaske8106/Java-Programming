package Array;
class Student
{
int rollno;
String name;
int marks;
}

public class studentarray {
    public static void main(String[] args) {
        Student s1=new Student();
        s1.rollno=101;
        s1.name="A";
        s1.marks=85;

        Student s2=new Student();
        s2.rollno=102;
        s2.name="B";
        s2.marks=90;

        Student s3=new Student();
        s3.rollno=103;
        s3.name="C";
        s3.marks=78;

        System.out.println(s1.rollno+" "+s1.name+" "+s1.marks);
        
        //Student arr[]={s1,s2,s3};
        Student arr[]=new Student[3];
        arr[0]=s1;  
        arr[1]=s2;
        arr[2]=s3;
        for(int i=0;i<arr.length;i++)
        {
            System.out.println("Roll No: "+arr[i].rollno);
            System.out.println("Name: "+arr[i].name);
            System.out.println("Marks: "+arr[i].marks);
            System.out.println();
        }
    
    

 System.out.println("Enhanced for loop");
    for(Student stud:arr)
    {
        System.out.println("Roll No: "+stud.rollno);
        System.out.println("Name: "+stud.name);
        System.out.println("Marks: "+stud.marks);
        System.out.println();
    }
}}