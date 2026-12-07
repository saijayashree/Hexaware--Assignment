package Attendace;

public class Task5 {
    public static void main(String[] args) {

        // String
        String str = "Java";
        str = str + " Programming";

        // StringBuilder
        StringBuilder sb = new StringBuilder("Java");
        sb.append(" Programming");

        // StringBuffer
        StringBuffer sbf = new StringBuffer("Java");
        sbf.append(" Programming");

        System.out.println("String       : " + str);
        System.out.println("StringBuilder: " + sb);
        System.out.println("StringBuffer : " + sbf);
    }
}