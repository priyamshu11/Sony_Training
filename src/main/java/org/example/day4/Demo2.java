package org.example.day4;

import org.example.day1.Read;

public class Demo2 {
    public static void main(String[] args) {
        int accountBalance=200000;
        int amountToWithdraw;
        try{
            System.out.println("Enter amount to withdraw:");
            amountToWithdraw= Read.sc.nextInt();
            if(amountToWithdraw>=accountBalance)throw new InsufficientBalance();
            //here we use Exception, because if we use simple sout, the code will continue, the code musnt'nt excute
            System.out.println("Please wait, your transaction is under process");
        }catch(InsufficientBalance e){
            System.out.println(e.getMessage());
        }
    }
}
