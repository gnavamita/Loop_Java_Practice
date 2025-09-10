package javaPrograms;

public class reverseString {
    public static void main(String[] args) {

        String str = "hello World";
        String str1 = "";
        char ch;
        for (int i=0; i<str.length(); i++){
            ch = str.charAt(i);
            str1 =  ch + str;

        }
        System.out.println("reversed string "+ str1);
    }

}
