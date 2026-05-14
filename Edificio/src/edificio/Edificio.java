/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package edificio;
import java.util.Scanner;

/**
 *
 * @author Diego
 */
public class Edificio {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner scan = new Scanner(System.in);
        
        int edad = 0;
        char autorizacion = 'n';
        
        System.out.print("Ingrese la Edad : ");
        edad = scan.nextInt();
        
        
        if (edad >= 18) { //En la primera etapa, el sistema debe verificar si la persona es mayor de edad (18 años o más)
            
            System.out.print("\nTiene Autorizacion? (Si o No) : ");
            autorizacion = scan.next().toLowerCase().charAt(0);
            
            switch (autorizacion) {
                case 's':
                    System.out.println("\n----------------");
                    System.out.println("Acceso Permitido");
                    System.out.println("----------------");
                break;
                
                case 'n':
                    System.out.println("\n----------------------------------");
                    System.out.println("Acceso Denegado [Falta de Permiso]");
                    System.out.println("----------------------------------");
                break;
                
                default:
                    System.out.println("\n---------------");
                    System.out.println("Acceso Denegado");
                    System.out.println("---------------");
                break;
            }//switch (autorizacion)
            
        } else {
            System.out.println("\n---------------");
            System.out.println("Acceso Denegado");
            System.out.println("---------------");
        }//if (edad >= 18)
        
    }//Void Main
}//Public Class
