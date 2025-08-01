package org.example.day2;

public class Demo4 {
    public static void main(String[] args) {
        int a=123;
        int b=045; //octal
        int c=0x45; //hex
        int d=0b111; //binary
        System.out.println("a:"+a);
        System.out.println("b"+b);
        Integer x=a; //boxing(primitive -> wrapper)
        int e=x;  //unboxing(wrapper-> primitive)

        System.out.println(Integer.toBinaryString(a));
        String s1= String.valueOf(a);   //Integer to String
        Integer i1=Integer.parseInt(s1); //string to integer
        Integer i2=Integer.valueOf(s1);
    }
}
