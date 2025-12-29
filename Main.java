package com.tka.Constructor.Player;



public class Main {
    public static void main(String[] args) {

        Player1 p1 = new Player1(18, "Virat Kohli", 7000, 4, "RCB");
        Player1 p1_copy = new Player1(p1);

        Player1 p2 = new Player1();
        Player1 p3 = new Player1(5000);

       

        System.out.println(p1.jersey_no);
        System.out.println(p1.p_name);
        System.out.println(p1.runs);
        System.out.println(p1_copy.team_name);
        
    }
}

