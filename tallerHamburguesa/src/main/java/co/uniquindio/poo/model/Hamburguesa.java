package co.uniquindio.poo.model;

public class Hamburguesa {

    private String pan;
    private String carne;
    private boolean queso;
    private boolean lechuga;
    private boolean tomate;
    private boolean cebolla;
    private boolean tocineta;
    private boolean salsaEspecial;
    private boolean dobleCarne;
    private boolean pepinillos;

    private Hamburguesa(Builder builder) {
        this.pan = builder.pan;
        this.carne = builder.carne;
        this.queso = builder.queso;
        this.lechuga = builder.lechuga;
        this.tomate = builder.tomate;
        this.cebolla = builder.cebolla;
        this.tocineta = builder.tocineta;
        this.salsaEspecial = builder.salsaEspecial;
        this.dobleCarne = builder.dobleCarne;
        this.pepinillos = builder.pepinillos;
    }

    public void mostrar() {
        System.out.println("Hamburguesa:");
        System.out.println("Pan: " + pan);
        System.out.println("Carne: " + carne);
        System.out.println("Queso: " + queso);
        System.out.println("Lechuga: " + lechuga);
        System.out.println("Tomate: " + tomate);
        System.out.println("Cebolla: " + cebolla);
        System.out.println("Tocineta: " + tocineta);
        System.out.println("Salsa especial: " + salsaEspecial);
        System.out.println("Doble carne: " + dobleCarne);
        System.out.println("Pepinillos: " + pepinillos);
    }


    @Override
    public String toString() {
        return "XXXXXXXXXX Hamburguesa:\n" +
                "Pan: " + pan + "\n" +
                "Carne: " + carne + "\n" +
                "Queso: " + queso + "\n" +
                "Lechuga: " + lechuga + "\n" +
                "Tomate: " + tomate + "\n" +
                "Cebolla: " + cebolla + "\n" +
                "Tocineta: " + tocineta + "\n" +
                "Salsa especial: " + salsaEspecial + "\n" +
                "Doble carne: " + dobleCarne + "\n" +
                "Pepinillos: " + pepinillos;
    }


    public static class Builder {

        private String pan;
        private String carne;
        private boolean queso;
        private boolean lechuga;
        private boolean tomate;
        private boolean cebolla;
        private boolean tocineta;
        private boolean salsaEspecial;
        private boolean dobleCarne;
        private boolean pepinillos;

        public Builder(String pan, String carne) {
            this.pan = pan;
            this.carne = carne;
        }

        public Builder queso(boolean valor) {
            this.queso = valor;
            return this;
        }

        public Builder lechuga(boolean valor) {
            this.lechuga = valor;
            return this;
        }

        public Builder tomate(boolean valor) {
            this.tomate = valor;
            return this;
        }

        public Builder cebolla(boolean valor) {
            this.cebolla = valor;
            return this;
        }

        public Builder tocineta(boolean valor) {
            this.tocineta = valor;
            return this;
        }

        public Builder salsaEspecial(boolean valor) {
            this.salsaEspecial = valor;
            return this;
        }

        public Builder dobleCarne(boolean valor) {
            this.dobleCarne = valor;
            return this;
        }

        public Builder pepinillos(boolean valor) {
            this.pepinillos = valor;
            return this;
        }

        public Hamburguesa build() {
            return new Hamburguesa(this);
        }
    }
}