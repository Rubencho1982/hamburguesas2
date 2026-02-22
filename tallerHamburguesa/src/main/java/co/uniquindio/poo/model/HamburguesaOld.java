package co.uniquindio.poo.model;

public class HamburguesaOld {
    private String pan;
    private String carne;
    private boolean queso;
    private boolean lechuga;
    private boolean tomate;
    private boolean cebolla;
    private boolean tocineta;
    private boolean salsaEspecial;
    private boolean dobleCarne;
    private boolean sinPepinillos;

    public HamburguesaOld(String pan, String carne,
                          boolean queso,
                          boolean lechuga,
                          boolean tomate,
                          boolean cebolla,
                          boolean tocineta,
                          boolean salsaEspecial,
                          boolean dobleCarne,
                          boolean sinPepinillos) {

        this.pan = pan;
        this.carne = carne;
        this.queso = queso;
        this.lechuga = lechuga;
        this.tomate = tomate;
        this.cebolla = cebolla;
        this.tocineta = tocineta;
        this.salsaEspecial = salsaEspecial;
        this.dobleCarne = dobleCarne;
        this.sinPepinillos = sinPepinillos;
    }

    public void mostrar() {
        System.out.println("Hamburguesa con: " + pan + ", " + carne +
                ", queso=" + queso +
                ", lechuga=" + lechuga +
                ", tomate=" + tomate +
                ", cebolla=" + cebolla +
                ", tocineta=" + tocineta +
                ", salsaEspecial=" + salsaEspecial +
                ", dobleCarne=" + dobleCarne +
                ", sinPepinillos=" + sinPepinillos);
    }
}
