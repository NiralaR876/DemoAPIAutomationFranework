package org.example;

public class Looping {
    public static void main(String[] args) {
        int x = 10;
        int result = 0;
//        if (x % 2 == 0) {
//            result =10;
//        } else {
//                result =20;
//            }


// instead of above 4 lines we can use below ternary operator

        result = x % 2 == 0 ? 10 :20;

        System.out.println(result);
        }
    }
