package Basics;

public class Counter {
    static int count = 0;
    int id;
    Counter(){
        count++;
        this.id = count;
        System.out.println("Object with id "+this.id+" created");

    }
    public static void main(String[] args){
        new Counter();
        new Counter();
        new Counter();
        new Counter();
        new Counter();
        System.out.println("No of object created: "+count);
    }
}
