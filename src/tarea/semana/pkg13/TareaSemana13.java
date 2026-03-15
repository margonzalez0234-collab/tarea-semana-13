/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea.semana.pkg13;
import java.util.Scanner;
/**
 *
 * @author Mauricio
 */
public class TareaSemana13 {

    /**
     * @param args the command line arguments
     */
     public static double calcularTotal(double precio, int cantidad) {
        double total = precio * cantidad;
        return total;
     }
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        double precio;
        int cantidad;
        System.out.println("ingrese el precio del producto");
        precio=sc.nextDouble();
        System.out.println("ingrese cantidad del producto");
        cantidad=sc.nextInt();
        
        double resultado = calcularTotal(precio, cantidad);
        System.out.println("El total de la compra es: $"+ resultado);
    }
     
}
