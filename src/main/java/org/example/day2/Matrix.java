package org.example.day2;

import org.example.day1.Read;

public class Matrix {
    int m1[][];
    public Matrix(){
        m1=new int[3][3];
    }

    public Matrix(int x, int y){
      m1=new int[x][y];
    }
    //Copy Constructor: Deep copy. different memory space is alloted  . shallow copy: same memory space , only referred
    public Matrix(Matrix obj){
        m1=obj.m1;
    }

    //Jagged Array:if every row has different number of columns
    public void readMatrix(){
        for(int i=0;i<m1.length;i++){
            for(int j=0;j<m1[i].length;j++){
               m1[i][j]= Read.sc.nextInt();
           }
        }
    }

    public void printMatrix(){
        for(int i=0;i<m1.length;i++){
            for(int x:m1[i]){
                System.out.print(x+" ");
            }
            System.out.println();
        }
    }

    public Matrix addMatrix(Matrix ob){
//        int m2[][]=new int[this.m1.length][this.m1[0].length];     this is 2d matrix, but return type ois array
        Matrix m2=new Matrix(this.m1.length, this.m1[0].length);
        for(int i=0;i<m1.length;i++){
            for(int j=0;j<m1[i].length;j++){
                m2.m1[i][j]=this.m1[i][j]+ob.m1[i][j];
            }
        }
        return m2;
    }

    public void finalize(){
        System.out.println("i am destructor");
        m1=null;
    }

}
