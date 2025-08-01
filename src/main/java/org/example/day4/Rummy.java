package org.example.day4;
import java.util.*;

public class Rummy {
    List<String> cards=new ArrayList<>();

    public void generateCards(String[] cardNames){
        for(int i=0;i<cardNames.length;i++){
            for(int j=2;j<=10;j++){
                cards.add(cardNames[i]+" "+j);
            }
            cards.add(cardNames[i]+" A");
            cards.add(cardNames[i]+" K");
            cards.add(cardNames[i]+" Q");
            cards.add(cardNames[i]+" J");
        }
        cards.add("Joker");
        cards.add("Joker");
    }
    public Rummy(){
        generateCards(new String[]{"Spades","Clubs","Diamond","Clubs"});
    }
    public void distributeCard(int numOfPlayers){
        Collections.shuffle(cards);
        int k=0;
        for(int i=0;i<numOfPlayers;i++){
            System.out.println("Player" + (i+1)+":");
            for(int j=0;j<5;j++){
                System.out.println(cards.get(k++));
            }
            System.out.println("-------");
        }
    }

}
