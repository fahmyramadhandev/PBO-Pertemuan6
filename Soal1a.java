/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Soal1;

/**
 *
 * @author nyx
 */
public class Soal1a {
    public static void main(String[] args) {
        System.out.println("---Indentifikasi bilangan prima atau bukan (1-20)---\n");
        for(int i=0;i<=20;i++){
            if(i<2){
                System.out.println(i+" : Adalah bukan bilangan prima");
                continue;
            }
            boolean isPrima = true;
            for(int j = 2;j <= Math.sqrt(i);j++){
                if(i % j == 0){
                    isPrima = false;
                    break;
                }
            }
            if(isPrima){ 
                System.out.println(i+" : Adalah bilangan prima");
            }
            else {
                System.out.println(i+" : Adalah bukan bilangan prima");
            }
        }
    }
}
