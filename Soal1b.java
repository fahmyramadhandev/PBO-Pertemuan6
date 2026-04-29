/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Soal1;

/**
 *
 * @author nyx
 */
public class Soal1b {
    public static void main(String[] args) {
        System.out.println("---Mengindentifikasi ganjil genap dari (0-20)---\n");
        int i = 0;
        while(i <= 20){
            if(i % 2 == 0){
                System.out.println(i+" : Adalah bilangan genap");
            }else{
                System.out.println(i+" : Adalah bilangan ganjil");
            }
            i++;
        }
    }
}
