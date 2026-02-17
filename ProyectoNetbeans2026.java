package com.mycompany.proyectonetbeans2026;

/**
 *
 * @author Alumno
 */
import java.util.Scanner;

public class ProyectoNetbeans2026 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Calculadora Basica");
        System.out.println("1.Sumar");
        System.out.println("2.Restar");
        System.out.println("3.Multiplicar");
        System.out.println("4.Dividir");
        System.out.println("Elige una opcion: ");
        int opcion=sc.nextInt();

        System.out.println("Introduce el primer numero: ");
        double a=sc.nextDouble();
        System.out.println("Introduce el segundo numero: ");
        double b=sc.nextDouble();

        double resultado=0;

        if (opcion == 1) resultado=a+b;
        else if (opcion == 2) resultado=a-b;
        else if (opcion == 3) resultado=a*b;
        else if (opcion == 4) resultado=a/b;

        System.out.println("Resultado: "+resultado);
    }
}
