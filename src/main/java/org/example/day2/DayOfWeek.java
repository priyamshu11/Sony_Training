package org.example.day2;

public enum DayOfWeek {
    //if only constants defined i.e line num 5  no semi colon, else use
    sunday("sun","orange"),monday("Moon","white"),tuesday("Mars","red"),wednesday("Mercury","Green"),thursday("Jupiter","Yellow"),friday("Venus","white"),saturday("Saturn","blue");
    String owner;
    String color;
    DayOfWeek(String x, String y){
        owner=x;
        color=y;
    }
    public void display(){
        System.out.println("Owner:"+owner+" color:"+color);
    }
}
