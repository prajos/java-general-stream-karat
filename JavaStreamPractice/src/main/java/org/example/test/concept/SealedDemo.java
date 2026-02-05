package org.example.test.concept;

/*Use an abstract class when you want to define a common interface and shared behavior for a general concept,
allowing future developers to create new, unforeseen subclasses.
Use a sealed class when you know and want to strictly limit all possible subclasses at compile time, providing
        guarantees for exhaustive handling in conditional logic.*/

// non-sealed allow to all


sealed class Vehicle permits Car, Bike, Truck, LegacyClass{

    public void foo(){
        System.out.println("This is Vehicle.");
    }

}

final class Car extends Vehicle{

}

final class Bike extends Vehicle{

}

////////////////////////////////////////////
sealed class Truck extends Vehicle permits TataTruck{

}
final class TataTruck extends Truck{

}

/////////////////////////////////////////////////////////////////////

non-sealed class LegacyClass extends Vehicle{

}
class FreeLegacy extends LegacyClass{

}

//////
final class Lion{ //extends Vehicle{
    ///
    ////'Lion' is not allowed in the sealed hierarchy

}

public class SealedDemo {

    public static void main(String[] args){
        System.out.println("Hi..");

        Car obj = new Car();
        Bike obj2 = new Bike();

        obj.foo();
        obj2.foo();

        TataTruck obj3 = new TataTruck();
        obj3.foo();

        FreeLegacy obj4 = new FreeLegacy();
        obj4.foo();

    }

}
