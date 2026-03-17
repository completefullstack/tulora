/*
* File: Main.java
* Author: Siegenthaler Alexandra
* Copyright: 2026, Siegenthaler Alexandra
* Group: Szoft II-E
* Date: 2026-03-14
* Github: https://github.com/completefullstack/tulora
* Licenc: MIT
*/

package com.example;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Dolgozók feldolgozása...");
        System.out.println("");
        List<Employee> empList = Storage.readFile();
        Solution.task01(empList);
        System.out.println("");
        System.out.println("");
        Solution.task02(empList);
       
    }
}