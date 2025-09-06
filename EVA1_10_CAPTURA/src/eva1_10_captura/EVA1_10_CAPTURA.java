/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva1_10_captura;

import java.util.Scanner;

/**
 *
 * @author acer
 */
public class EVA1_10_CAPTURA {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double far, cent;
        System.out.println("Temperatura en grados farenheit:");
        far = input.nextDouble();
        cent = 5 * (far - 32) / 9;
        System.out.println("La temperatura de cent es:");
        System.out.println(cent);
        
        
        
        
     
    }
    
}
