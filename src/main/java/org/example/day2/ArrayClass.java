package org.example.day2;
import java.util.*;
public class ArrayClass {
    int[] arr;
    public ArrayClass(){
        arr= new int[10];
    }
    public ArrayClass(int n){
        arr =new int[n];
    }
    public void readArray(){

    }
    public void horiz(){


    }
    public void vert(){

    }
    public void sort(){
        Arrays.sort(arr);
        horiz();
    }
    
}
