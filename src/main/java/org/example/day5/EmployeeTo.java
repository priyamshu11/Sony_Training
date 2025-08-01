package org.example.day5;

import java.time.LocalDate;

public class EmployeeTo implements Comparable<EmployeeTo> {
    private String name;
    private String city;
    private LocalDate date;

    public EmployeeTo(String name, String city, LocalDate date) {
        this.name = name;
        this.city = city;
        this.date = date;
    }

    public EmployeeTo() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "EmployeeTo{" +
                "name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", date=" + date +
                '}';
    }
    //implements Comparator
    //2 arguments


    //implements Comparable
    //1 argument
    @Override
    public int compareTo(EmployeeTo o) {
        if(o instanceof EmployeeTo){
//            return (this.getCity().compareTo(((EmployeeTo)o).getCity())); //Descending order
            return (this.getCity().compareTo(((EmployeeTo)o).getCity())); //Ascending Order
        }
        return 0;
    }
}
