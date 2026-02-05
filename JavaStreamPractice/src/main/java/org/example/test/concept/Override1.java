package org.example.test.concept;

class A{

    private void foo(){
        System.out.println("Class A");
    }
}

class B extends A{

    public void foo(){
        System.out.println("Class B");
    }

}

public class Override1 {

    public static void main(String[] args){
        System.out.println("This is...");

        A obj = new B();
        //obj.foo();

    }

}
