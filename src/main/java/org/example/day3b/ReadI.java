package org.example.day3b;

public interface ReadI {
    public void read();
}
//No 2 interface can be public in same file
interface SetI{
    public void setData(int x, int y);
}

interface DisplayI{
    public void display();
}

interface ComputeI{
    public void compute();
}
interface ArithmeticI extends SetI,DisplayI,ComputeI{

}