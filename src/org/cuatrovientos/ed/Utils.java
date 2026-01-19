package org.cuatrovientos.ed;

import java.util.Scanner;

public class Utils {

    public static int show_menu() {

        Scanner scan = new Scanner(System.in);

        System.out.println("*****Welcome*****");
        System.out.println("0:Salir");
        System.out.println("1:Añadir");
        System.out.println("2:Borrar");
        System.out.println("3:Mostrar total");
        System.out.println("");

        return Integer.parseInt(scan.nextLine());
    }

    public static void state_machine(int opt, Invoice factura) {

        Scanner scan = new Scanner(System.in);

        switch (opt) {
        case 1:
            System.out.print("Nombre: ");
            String name = scan.nextLine();
            System.out.print("Cantidad: ");
            int qty = Integer.parseInt(scan.nextLine());
            System.out.print("Precio: ");
            float price = Float.parseFloat(scan.nextLine());

            factura.add(new Product(name, qty, price));
            break;

        case 2:
            System.out.print("Índice a borrar: ");
            int index = Integer.parseInt(scan.nextLine());
            factura.remove(index);
            break;

        case 3:
            System.out.println("Total: " + factura.total());
            break;
        }
    }
}
