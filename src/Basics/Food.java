package Basics;

public class Food {
    String name;
    double price;
    public void prep(){
        System.out.println("Food is preparing!");
    }
    public void foodInfo(){
        System.out.println("Name: "+this.name);
        System.out.println("Price: "+this.price);
    }
}

class Burger extends Food implements Discount , Packege {
    Burger(String name , double price) {
        this.name = name;
        this.price = price;
    }
    public void prep(){
        System.out.println("Burger is preparing!!");
    }

}

class Pizza extends Food implements Discount , Packege {

    Pizza(String name , double price) {
        this.name = name;
        this.price = price;
    }

    public void prep(){
        System.out.println("Pizza is preparing!!");
    }

}

interface Discount {
    default void discountable(){
        System.out.println("Discounting!");
    }
}

interface Packege {
    default void packaging(){
        System.out.println("Getting packed!");
    }
    default void deliverable(){
        System.out.println("Getting delivered!");
    }
}

class Test {
    public static void main(String[]args){
        Food b1 = new Burger("Maharaja mac",180);
        b1.foodInfo();
        b1.prep();
        ((Discount)b1).discountable();
        ((Packege)b1).packaging();
        ((Packege)b1).deliverable();
        Food p1 = new Pizza("Margarita double cheese pizza",340);
        p1.foodInfo();
        p1.prep();
        ((Discount)p1).discountable();
        ((Packege)p1).packaging();
        ((Packege)p1).deliverable();
    }
}