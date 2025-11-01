/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package kalkulator.sederhana;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class KalkulatorSederhana {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    
        Scanner input = new Scanner(System.in);

        System.out.println("Pilihlah operasi berikut");
        System.out.println("1. penjumlahan");
        System.out.println("2. pengurangan");
        System.out.println("3. perkalian");
        System.out.println("4. pembagian");
        System.out.println("Masukkan pilihan dengan mengetik salah satu angka diatas");
        
        int menu;
        menu = input.nextInt();
        
        switch(menu){
            case 1:
                System.out.println("Masukkan Angka Pertama");
                int a,b;
                a = input.nextInt();
                System.out.println("Masukkan Angka Kedua");
                b = input.nextInt();
                
                System.out.println("hasil dari " + a + " + " + b + " = " + (a+b));
                break;
                
                case 2:
                System.out.println("Masukkan Angka Pertama");
//                int a,b;
                a = input.nextInt();
                System.out.println("Masukkan Angka Kedua");
                b = input.nextInt();
                
                System.out.println("hasil dari " + a + " - " + b + " = " + (a-b));
                break;
                
                case 3:
                System.out.println("Masukkan Angka Pertama");
                a = input.nextInt();
                System.out.println("Masukkan Angka Kedua");
                b = input.nextInt();
                
                System.out.println("hasil dari " + a + " * " + b + " = " + (a*b));
                break;
                
                case 4:
                System.out.println("Masukkan Angka Pertama");
                a = input.nextInt();
                System.out.println("Masukkan Angka Kedua");
                b = input.nextInt();
                
                System.out.println("hasil dari " + a + " / " + b + " = " + (a/b));
                break;
        }
        
    
    }
}