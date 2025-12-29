package com.tka.Constructor.Player;

import tka.Constructor.Person;

//package tka.Constructor;

public class Player1 {

    int jersey_no;
    String p_name;
    int runs;
    int wickets;
    String team_name;

    // Zero parameterized constructor
    Player1() {
        System.out.println("Zero parameterized constructor");
    }

    // Parameterized constructor
    Player1(int j, String n, int r, int w, String t) {
        jersey_no = j;
        p_name = n;
        runs = r;
        wickets = w;
        team_name = t;
        System.out.println("Parameterized constructor");
    }

    // One parameterized constructor
    Player1(int r) {
        runs = r;
        System.out.println("One parameterized constructor");
    }

    // Copy constructor
    Player1(Player1 p) {
        System.out.println("Copy constructor");
        jersey_no = p.jersey_no;
        p_name = p.p_name;
        runs = p.runs;
        wickets = p.wickets;
        team_name = p.team_name;
    }

    // Constructor using another class object
    Player1(Person p1) {
        jersey_no = p1.roll;
        System.out.println("Constructor using Person object");
    }
}
