package org.example.day1;


public class Demo4 {
    public static void main(String[] args) {
        
        Addition ad=new Addition();
        ad.setData(10,20);
        ad.compute();
        ad.display();
        ad=new Addition();
        ad.display();
//        int a;    Error: variable inside the method not initialized (main method)

    }
}
