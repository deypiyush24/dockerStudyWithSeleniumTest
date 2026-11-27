package org.example;

/* This is enum class which Extends ENUM as superclass all things are Objects */
enum NameOfTheDay {
    Monday, Tuesday, Wednesday, Thrusday, Friday, Saturday, Sunday; // This are Object of enum Class which is static in nature We call NameOfTheDay.Monday

}

enum Laptops {
    //   NameOfTheDay value = NameOfTheDay.Monday; //Here NameOfTheDay.Monday will give the Object of that class like  = new NameOfTheDay();
    Macbook(2000),XPAs(5000),Surface(40000),ThinkPad;  // As they are Objects passing the value means calling paramaterised contructor



    
    private int price;

    private Laptops() {

        this.price = 500;
    }
    /** Enum can't extended and Object can't be created so contructor is private in nature */
    private Laptops(int price)         
    {
        this.price = price;
    }
    public int getPrice()
    {
        return price;
    }



}

public class ENUMUseCase {

    public static void main(String[] args) {

        // System.out.println("Hello World");

        System.out.println(Laptops.Macbook.getPrice());



    


        ENUMUseCase.getTheDay(95);
    
    }

    private static void getTheDay(int day) {
        switch (day) {
            case 0 -> System.out.println(NameOfTheDay.Sunday);
            case 1 -> System.out.println(NameOfTheDay.Monday);
            case 2 -> System.out.println(NameOfTheDay.Tuesday);
            case 3 -> System.out.println(NameOfTheDay.Wednesday);
            case 4 -> System.out.println(NameOfTheDay.Thrusday);
            case 5 -> System.out.println(NameOfTheDay.Friday);
            case 6 -> System.out.println(NameOfTheDay.Saturday);
            default -> System.out.println("Invalid day");

        }

    }

}
