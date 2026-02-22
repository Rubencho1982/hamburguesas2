package co.uniquindio.poo;

import co.uniquindio.poo.model.HamburguesaLombok;

public class Main {
    public static void main(String[] args) {

        // === Hamburguesa Clásica ===
        HamburguesaLombok h1 = HamburguesaLombok.builder()
                .pan("Brioche")
                .carne("Res")
                .queso(true)
                .lechuga(true)
                .tomate(true)
                .pepinillos(true)
                .build();

        System.out.println("Hamburguesa 1 (Clásica):");
        System.out.println(h1);
        System.out.println();

        // === Hamburguesa Doble Carne ===
        HamburguesaLombok h2 = HamburguesaLombok.copy(h1);
        h2.setQueso(false);
        h2.setDobleCarne(true);
        h2.setPan("Integral");

        System.out.println("Hamburguesa 2 (Doble Carne):");
        System.out.println(h2);
        System.out.println();

        // === Hamburguesa Picante ===
        HamburguesaLombok h3 = HamburguesaLombok.builder()
                .pan("Pan Negro")
                .carne("Pollo")
                .queso(true)
                .lechuga(true)
                .tocineta(true)
                .salsaEspecial(true)
                .pepinillos(false)
                .build();

        System.out.println("Hamburguesa 3 (Picante):");
        System.out.println(h3);
        System.out.println();

        // === Hamburguesa Premium ===
        HamburguesaLombok h4 = HamburguesaLombok.builder()
                .pan("Brioche gourmet")
                .carne("Res")
                .queso(true)
                .lechuga(true)
                .tomate(true)
                .cebolla(true)
                .tocineta(true)
                .salsaEspecial(true)
                .dobleCarne(true)
                .pepinillos(true)
                .build();

        System.out.println("Hamburguesa 4 (Premium):");
        System.out.println(h4);

    }
}