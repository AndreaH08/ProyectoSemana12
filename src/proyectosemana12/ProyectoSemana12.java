/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectosemana12;
import java.util.Scanner;
/**
 *
 * @author USER
 */
public class ProyectoSemana12 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Crear matriz asientos 3x4
        int [][] asientos = new int[3][4];
        
        // Solicitar datos
        System.out.println("Ingrese fila (0 a 2): ");
        int f = sc.nextInt();
        System.out.println("Ingrese columna (0 a 3): ");
        int c = sc.nextInt();
        
        // Asignar asiento
        if (f >= 0 && f < 3 && c >= 0 && c <4){
            asientos [f][c] = 1;
        } else {
        System.out.println("Coordenadas fuera de rango.");
        }
           // Mostrar estado de la sala 
           System.out.println("\nEstado de la sala:");
           for (int i = 0; i < 3; i++){
              for (int j = 0; j < 4; j++){
                  System.out.print(asientos[i][j] + " "); 
              }
              System.out.println(); 
              
           }
           sc.close();
    }
    
}
