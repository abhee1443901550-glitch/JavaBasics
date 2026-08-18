package Basics;

public class Var {
    String name;
    int age;
    public void setter(){
        this.name = "JOJO";
        this.age = 18;
    }
    public void getter(){
        System.out.println("The name is:"+name);
        System.out.println("The age is:"+age);
    }
    public static void main() {
        System.out.println("Hello world how are you i am coming to rule here!!");
        Var v = new Var();
        v.setter();
        v.getter();
    }

}
