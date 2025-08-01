package org.example.day5;

import java.time.LocalDate;
import java.time.Month;
import java.time.Period;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DemoEmployee  {
    public static void main(String[] args) {
                List<EmployeeTo> emp=new ArrayList<>();
                emp.add(new EmployeeTo("raki","Bengaluru",LocalDate.of(2003, Month.FEBRUARY,4)));
                emp.add(new EmployeeTo("baki","mangaluru",LocalDate.of(2007, Month.AUGUST,7)));
                emp.add(new EmployeeTo("laki","uru",LocalDate.of(2009, Month.APRIL,9)));
                emp.add(new EmployeeTo("taki","udupi",LocalDate.of(2010, Month.JULY,11)));
                emp.add(new EmployeeTo("maki","udupi",LocalDate.of(1995, Month.JULY,11)));

                emp.forEach(System.out::println);
                System.out.println("-------------------------------------------------");
                System.out.println("Belonging to udupi city");
                emp.stream().filter((em)->(em.getCity().equals("udupi"))).forEach(System.out::println);

                System.out.println("Display only names");
                emp.stream().map((em)->(em.getName())).forEach(System.out::print);

                System.out.println("born on particular month");
                emp.stream().filter((em)->(em.getDate().getMonth().equals(Month.APRIL))).forEach(System.out::println);

                System.out.println("Age>25:--------");
                emp.stream().filter((em)->(em.getCity().equals("udupi"))).forEach(System.out::println);

        System.out.println("No.of emp in bnglr city");
        Long c1=emp.stream().filter((em)->(em.getCity().equals("udupi"))).count();
        System.out.println("count:"+c1);

        System.out.println("\n Names sorted:----");
        Collections.sort(emp,(x,y)->(x.getName().compareTo(y.getName())));
        emp.forEach(System.out::println);

        Collections.sort(emp);
        emp.forEach(System.out::println);

        System.out.println("Age wise display..");
        emp.stream().filter((x)->(
            (Period.between(x.getDate(),LocalDate.now()).getYears()>25))).forEach(System.out::println);

    }


}
