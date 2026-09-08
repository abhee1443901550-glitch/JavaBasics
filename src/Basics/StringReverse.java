package Basics;

public class StringReverse
{
    public static void main(String[] args)
    {
        String s = "NIHON";
        char[] newstr = s.toCharArray();
        int lastIndex = newstr.length-1;
        for (int i = 0; i < newstr.length/2; i++) {
            char temp = newstr[i];
            newstr[i] = newstr[lastIndex];
            newstr[lastIndex] = temp ;
            lastIndex--;
        }
        String ns = new String(newstr);
        System.out.println(ns);
    }
}
