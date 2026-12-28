package org.example;

public class Logical {
    public static void main(String[] args) {
    double x =35.67;
    double y =45.45;

    int a=20;
    int b=30;
    boolean c = x>y || a<b;
    boolean d = x>y && a<b;
    System.out.println("Value for C: "+c);
    boolean e=!c;
    System.out.println("Value for `e: "+e);
    System.out.println("Value for D: "+d);
}
}
