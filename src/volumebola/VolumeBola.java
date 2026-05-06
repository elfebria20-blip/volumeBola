/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package volumebola;
import java.util.Scanner;
/**
 *
 * @author macproi52019
 */
public class VolumeBola {
    public double volume_bola(int diameter){
        int r = diameter / 2;
        return (4.0/3) * Math.PI * r * r * r;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        VolumeBola b = new VolumeBola();
        
        System.out.print("Masukkan diameter : ");
        int d = input.nextInt();
        
        System.out.println("Volume Bola = " + b.volume_bola(d));
    }
    
}
