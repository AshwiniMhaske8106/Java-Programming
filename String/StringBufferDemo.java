package String;

public class StringBufferDemo{
    public static void main(String[] args) {
        StringBuffer sb=new StringBuffer();
        System.out.println(sb.capacity()); //16
        StringBuffer sb1=new StringBuffer("Ashwini");
        System.out.println(sb1.capacity());  //21 
        System.out.println(sb1.length());  //7
        sb1.append(" Mhaske");
        System.out.println(sb1); //output: Ashwini Mhaske
       // String str =sb1.toString();//converting stringbuffer to string
       sb1.deleteCharAt(3);
       System.out.println(sb1); //output: Ashini Mhaske
       sb1.insert(3,"w");
       System.out.println(sb1); //output: Ashwini Mhaske
       sb1.setLength(50);
       System.out.println(sb1.length()); //output: 50
    }
}
