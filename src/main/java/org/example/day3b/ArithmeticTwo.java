package org.example.day3b;



public abstract class ArithmeticTwo implements ArithmeticI {
    int num1;
    int num2;
    int result;
//type in method name, and press ctrl + space
    @Override
    public void setData(int x, int y) {
        this.num1=x;
        this.num2=y;
    }

    @Override
    public void display() {
        System.out.println("Num1:"+ num1 +"Num2:"+num2+"result:"+result);
    }
}
