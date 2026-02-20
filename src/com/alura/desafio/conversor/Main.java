package com.alura.desafio.conversor;

import com.alura.desafio.conversor.model.Moneda;
import com.alura.desafio.conversor.servicio.ConversorService;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String simbolStart = "¥";
        String simbolEnd = "_";
        Map<Integer, Moneda>  monedas = new LinkedHashMap<>();
        monedas.put(1, new Moneda("Euro", "EUR"));
        monedas.put(2, new Moneda("Dolar", "USD"));
        monedas.put(3, new Moneda("Yen Japones", "JPY"));
        monedas.put(4, new Moneda("Peso Colombiano", "COP"));
        monedas.put(5, new Moneda("Peso Mexicano", "MXN"));
        monedas.put(6, new Moneda("Real Brasileño", "BRL"));

        // menu

        System.out.printf("""
                
                
                %s Bienvenido al conversor One-Alura %s
                \t\t\t Opciones de Monedas 
                """.formatted(simbolStart.repeat(20), simbolStart.repeat(20)));



        for (Map.Entry<Integer, Moneda> entry : monedas.entrySet()) {
            System.out.println("\t\t\t" + entry.getKey() + ". " + entry.getValue().getNombre());
        }

        System.out.println(simbolEnd.repeat(70));
        System.out.println("");

        System.out.println("Selecciona moneda base: ");
        int seleccionBase = input.nextInt();
        String codMonedaBase = monedas.get(seleccionBase).getCodigo();

        int seleccionDestino;
        String codMonedaDestino;
        do {
            System.out.println("Selecciona moneda destino: ");
            seleccionDestino = input.nextInt();
            codMonedaDestino = monedas.get(seleccionDestino).getCodigo();

            if(seleccionDestino == seleccionBase){
                System.out.println("No debes elegir la misma moneda, intenta nuevamente");
            }
        }
        while (seleccionBase == seleccionDestino);

        System.out.println("ingrese cantidad a convertir");
        double cantidad = input.nextDouble();

        ConversorService convertir = new ConversorService();

        double resultado = convertir.covierte(cantidad, codMonedaBase, codMonedaDestino);

        System.out.printf("%.2f %s equivalen a %.2f %s%n", cantidad, codMonedaBase, resultado, codMonedaDestino);

    }
}
