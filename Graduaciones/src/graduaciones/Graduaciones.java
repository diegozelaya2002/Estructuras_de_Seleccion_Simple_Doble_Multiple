/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package graduaciones;
import java.util.Scanner;

/*
 * 
 * Tiene que desarrollar un algoritmo que tenga la capacidad de
 * sacar el promedio final de tres asignaturas diferentes. Para
 * cada asignatura deberia de ingresar una nota acumulativa y una
 * nota examen.
 * 
 * Ejemplo:
 * 1. Programacion -> NotaAcum = 40, NotaExamen = 30
 * 2. Base Datos -> NotaAcum = 30, NotaExamen = 35
 * 3. Ofimatica -> NotaAcum = 50, NotaExamen = 50
 * 
 * Para cada nota final de la clase, determinar si esta aprobado o no.
 * Se pasa con 65 cada clase.
 * 
 * Una vez con las notas finales, sacar el promedio general del periodo,
 * si el promedio final es arriba de 95 -> Mensaje "Suma CumLaude"
 * si el promedio final es arriba de 90 -> Mensaje "Magna CumLaude"
 * si el promedio final es arriba de 85 -> Mensaje "CumLaude"
 * 
 */

public class Graduaciones {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner scan = new Scanner(System.in);
        
        double notaAcum = 0.0;
        double notaExam = 0.0;
        double primeraAsig = 0.0;
        double segundaAsig = 0.0;
        double terceraAsig = 0.0;
        double promFinal = 0.0;
        String claseUno = "Vacio";
        String claseDos = "Vacio";
        String claseTres = "Vacio";
        
        System.out.println("------------------------------------------");
        System.out.println("BIENVENIDO(A) AL MEDIDOR DE PROMEDIO FINAL");
        System.out.println("------------------------------------------");
        
        //------------------------------------------------------------------------------
        System.out.println("");
        System.out.printf("Nombre de Primera Asignatura: ");
        claseUno = scan.nextLine();
        
        System.out.print("Nota Acumulativa (0-50) : ");
        notaAcum = scan.nextDouble();
        
        System.out.print("Nota Examen (0-50) : ");
        notaExam = scan.nextDouble();
        scan.nextLine();
        
        primeraAsig = notaAcum + notaExam;
        
        //------------------------------------------------------------------------------
        System.out.println("");
        System.out.printf("Nombre de Segunda Asignatura: ");
        claseDos = scan.nextLine();
        
        System.out.print("Nota Acumulativa (0-50) : ");
        notaAcum = scan.nextDouble();
        
        System.out.print("Nota Examen (0-50) : ");
        notaExam = scan.nextDouble();
        scan.nextLine();
        
        segundaAsig = notaAcum + notaExam;
        
        //------------------------------------------------------------------------------
        System.out.println("");
        System.out.printf("Nombre de Tercera Asignatura: ");
        claseTres = scan.nextLine();
        
        System.out.print("Nota Acumulativa (0-50) : ");
        notaAcum = scan.nextDouble();
        
        System.out.print("Nota Examen (0-50) : ");
        notaExam = scan.nextDouble();
        scan.nextLine();
        
        terceraAsig = notaAcum + notaExam;
        
        //------------------------------------------------------------------------------
        System.out.println("");
        System.out.println("-----------------------------------");
        if (primeraAsig >= 65) {
            System.out.printf("1. %s APROBADA con %.1f \n",claseUno,primeraAsig);
        } else {
            System.out.printf("1. %s REPROBADA con %.1f \n",claseUno,primeraAsig);
        }
        
        if (segundaAsig >= 65) {
            System.out.printf("2. %s APROBADA con %.1f \n",claseDos,segundaAsig);
        } else {
            System.out.printf("2. %s REPROBADA con %.1f \n",claseDos,segundaAsig);
        }
        
        if (terceraAsig >= 65) {
            System.out.printf("3. %s APROBADA con %.1f \n",claseTres,terceraAsig);
        } else {
            System.out.printf("3. %s REPROBADA con %.1f \n",claseTres,terceraAsig);
        }
        
        promFinal = (primeraAsig + segundaAsig + terceraAsig) / 3;
        
        System.out.println("-----------------------------------");
        System.out.printf("Su Promedio Final es %.1f \n",promFinal);
        
        if (promFinal >= 95) {
            System.out.println("Suma CumLaude");
        } else if (promFinal >= 90) {
            System.out.println("Magna CumLaude");
        } else if (promFinal >= 85) {
            System.out.println("CumLaude");
        }
        
        System.out.println("-----------------------------------");
        System.out.println("");
        
    }//Void Main
    
}//Public Class
