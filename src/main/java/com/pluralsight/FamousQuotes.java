package com.pluralsight;

import java.util.Scanner;

public class FamousQuotes {
    public static void main(String[] args) {
        boolean run = true;
//
        while(run){
            try {
                Scanner scannington = new Scanner(System.in);
                //famous quotes
                String[] famous_quotes= {"If you want to find the secrets of the universe, think in terms of energy, frequency and vibration. -Nicola Tesla",
                        "A memory without the emotional charge is called wisdom.-Joe Dispenza","No problem can be solved from the same level of consciousness that created it -Albert Einstein",
                        "Infinite patience produces immediate results.-Wayne Dyer", "" +
                        "Watch your thoughts; they become words. Watch your words; they become actions.-Lao Tzu",
                        "\"Assume the feeling of your wish fulfilled and observe the route that your attention follows.-Neville Goddard",
                        "The mind, once stretched by a new idea, never returns to its original dimensions -Ralph Waldo Emerson"
                        ,"Until you make the unconscious conscious, it will direct your life and you will call it fate -Carl Jung",
                        "Yesterday I was clever, so I wanted to change the world. Today I am wise, so I am changing myself.-Rumi",
                        "As above, so below; as within, so without -Hermes Trismegistus",
                        "Imagination is more important than knowledge. Knowledge is limited. Imagination encircles the world -Bruce H Lipton" };

                System.out.println("Please select a number between 1 and 10");

                int index = scannington.nextInt();

                System.out.println(famous_quotes[index]);
            } catch (Exception e){

                System.out.println(e.getMessage());
            }
        }
    }
}
