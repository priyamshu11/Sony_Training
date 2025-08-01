package org.example.day5;

import java.util.ArrayDeque;
import java.util.Deque;

//Double ended queue
public class Demo4 {
    public static void main(String[] args) {
        Deque<Integer> q1= new ArrayDeque<>();
        q1.add(10);
        q1.add(20);// insert data @ bottom
        System.out.println(q1);
        q1.push(30); //inset data @ top
        System.out.println(q1);
        System.out.println(q1.pop());// remove item from top
        System.out.println(q1);
        System.out.println(q1.remove()); //remove from top, same as in queue /deque
    }
}
