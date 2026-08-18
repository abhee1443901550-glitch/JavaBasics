package Basics;

public class Student_1 {
    String name;
    int marks;
    public static void main(String[] args) {
        Student_1[] s = new Student_1[3];
        s[0] = new Student_1();
        s[1] = new Student_1();
        s[2] = new Student_1();
        s[0].name = "Luffy";
        s[1].name = "Zoro";
        s[2].name = "Sanji";
        s[0].marks = 88;
        s[1].marks = 75;
        s[2].marks = 69;
        for(int i = 0;i < s.length;i++) {
            System.out.println("Name : " + s[i].name);
            System.out.println("Marks : " + s[i].marks);
            System.out.println();
        }
    }
}
