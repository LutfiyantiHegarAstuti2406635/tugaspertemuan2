package com.mycompany.latihan2;
import java.util.Scanner;

public class No3 {
    public static void main(String[] args) {
        char karakter1 = '1';
        char karakter2 = '2';
        
        int ascii1 = (int) karakter1;
        int ascii2 = (int) karakter2;
        
        int jumlah = ascii1 + ascii2;
        
        System.out.println("ASCII '1' = " + ascii1);
        System.out.println("ASCII '2' = " + ascii2);
        System.out.println("Jumlah ASCII = " + jumlah);
    }
}
