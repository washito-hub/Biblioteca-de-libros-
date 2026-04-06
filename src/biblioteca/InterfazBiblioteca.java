/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteca;

/**
 *
 * @author BRANDON
 */
import java.util.Scanner;

public class InterfazBiblioteca {
    private Controlador controlador;
    private Scanner sc;

    public InterfazBiblioteca() {
        controlador = new Controlador();
        sc = new Scanner(System.in);
    }

    public void mostrar() {
        int opcion;

        do {
            System.out.println("\n1. Agregar");
            System.out.println("2. Eliminar");
            System.out.println("3. Buscar");
            System.out.println("4. Listar");
            System.out.println("0. Salir");
            System.out.print("Opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Titulo: ");
                    String t = sc.nextLine();
                    System.out.print("Autor: ");
                    String a = sc.nextLine();
                    controlador.agregar(t, a);
                    break;

                case 2:
                    System.out.print("Titulo a eliminar: ");
                    controlador.eliminar(sc.nextLine());
                    break;

                case 3:
                    System.out.print("Titulo a buscar: ");
                    controlador.buscar(sc.nextLine());
                    break;

                case 4:
                    controlador.listar();
                    break;
            }

        } while (opcion != 0);
    }
}