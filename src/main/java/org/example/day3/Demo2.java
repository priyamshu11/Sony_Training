package org.example.day3;

public class Demo2 {
    public static void main(String[] args) {
        //binding-> based on data compiler , it will call respective datatype methods
        System.out.println(new Add().getAdd(10,20)); // here 1 obj is created and 1 obj has been GC, cuz there is no reference for the obj created
    }
}
