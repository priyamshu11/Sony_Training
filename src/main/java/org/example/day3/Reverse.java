package org.example.day3;

public class Reverse {

//this logic wont work as Integer number passed, will be converted to binary,and output will be reversed binary
// solutiom is pass reversed stirng
    //   public Integer rev(Integer a){
//       return Integer.reverse(a);
//   }
//   public StringBuilder rev(String s){
//       StringBuilder sb=new StringBuilder(s);
//       return sb.reverse();
//   }
//   public Long rev(Long l){
//       return Long.reverse(l);
//   }



   //Creative Logic

    public int reverse(int n){
       return Integer.parseInt(reverse((String.valueOf(n))));  // using the function already given to return reversed string
    }
    public String reverse(String n){
       return new StringBuffer(n).reverse().toString();
    }

    //Float conversion -> 123.3456->321.6543
    public float reverse(float n){
        //return Float.parseFloat((reverse(String.valueOf(n)));//internally float was converted into int , hence err thrown
        //--------------------
        //to correct the err, store it in a variable and then convert it
//        String s1= String.valueOf(n);
//        return Float.parseFloat(s1);
        //--------------------------------------------------
        String s1= String.valueOf(n);
        String parts[]=s1.split("\\.");
        String s2=reverse(parts[0]);
        String s3=reverse(parts[1]);
        return Float.parseFloat((s2+"."+s3));


    }
}
