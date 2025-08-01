package org.example.day1;


public class Addition {
    int num1;
    int num2;
    static int result;
    public void read(){
        System.out.println("Enter two numbers:");
        num1=Read.sc.nextInt();
        num2=Read.sc.nextInt();
//        result=num1+num2 //against single resposibility
    }
    public void compute(){
        result =num1+num2;
    }

    public void display(){
        System.out.println("Num1:"+num1+" Num2:"+num2+"Num1+Num2="+result);
    }
    public void setData(int num1, int num2){
        this.num1=num1;
        this.num2=num2;
    }
}
