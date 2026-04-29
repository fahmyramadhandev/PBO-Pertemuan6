package Soal2;

import java.util.Scanner;

public class Soal2 {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan nilai n (maks 10) : ");
        int n = input.nextInt();
        
        if (n > 10) {
            System.out.println("Nilai n tidak boleh lebih dari 10!");
        } else {
            
            System.out.print("  ");
            for (int i = 1; i <= n; i++) {
                System.out.print("\t" + i);
            }
            System.out.println();
            
            for (int i = 1; i <= n; i++) {
                System.out.print(i);
                for (int j = 1; j <= n; j++) {
                    System.out.print("\t" + (i * j));
                }
                System.out.println();
            }
        }
        
    }
}
