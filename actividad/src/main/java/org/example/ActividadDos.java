package org.example;

import java.util.Scanner;

public class ActividadDos {
    public static void main(String[] args) {
        Scanner lea = new Scanner(System.in);
       String nombreProducto;
       double precioProducto;
       int cantidadProducto;
       double totalProducto;
       double totalDia = 0;
       int ventasAltas = 0;
       int ventasBajas = 0;
       String N = "si";

        System.out.println("Desea ingresar una venta");
        N = lea.nextLine().toLowerCase();

        while (N.equals("si")) {
            System.out.println("Nombre del producto");
            nombreProducto = lea.nextLine();
            System.out.println("Precio del producto");
            precioProducto = lea.nextDouble();
            System.out.println("Cantidad vendida del producto");
            cantidadProducto = lea.nextInt();

            lea.nextLine();

            totalProducto = precioProducto * cantidadProducto;

            if(totalProducto >= 100000) {
                ventasAltas++;
            }

            if(totalProducto <= 50000) {
                ventasBajas++;
            }

            totalDia = totalDia + totalProducto;
            System.out.println("Desea ingresar otra venta");
            N = lea.nextLine().toLowerCase();

        }

        System.out.println("//////// Result ////////");
        System.out.println("Total general del dia: " + totalDia);
        System.out.println("Total de altas: " + ventasAltas);
        System.out.println("Total de bajas: " + ventasBajas);

        if(totalDia >= 500000) {
            System.out.println("Buen dia de ventas");
        }
        if(totalDia >= 200000 && totalDia <= 499999) {
            System.out.println("Dia Regular en ventas");
        }
        if(totalDia < 200000) {
            System.out.println("Pocas ventas el dia de hoy");
        }
    }

}
