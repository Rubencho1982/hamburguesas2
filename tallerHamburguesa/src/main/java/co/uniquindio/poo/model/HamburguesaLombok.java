package co.uniquindio.poo.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Builder
@ToString
@Getter
@Setter
public class HamburguesaLombok {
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

    public static HamburguesaLombok copy(HamburguesaLombok h) {
        return HamburguesaLombok.builder()
                .pan(h.getPan())
                .carne(h.getCarne())
                .queso(h.isQueso())
                .lechuga(h.isLechuga())
                .tomate(h.isTomate())
                .cebolla(h.isCebolla())
                .tocineta(h.isTocineta())
                .salsaEspecial(h.isSalsaEspecial())
                .dobleCarne(h.isDobleCarne())
                .pepinillos(h.isPepinillos())
                .build();
    }

    public String getPan() {
        return pan;
    }

    public void setPan(String pan) {
        this.pan = pan;
    }

    public String getCarne() {
        return carne;
    }

    public void setCarne(String carne) {
        this.carne = carne;
    }

    public boolean isQueso() {
        return queso;
    }

    public void setQueso(boolean queso) {
        this.queso = queso;
    }

    public boolean isLechuga() {
        return lechuga;
    }

    public void setLechuga(boolean lechuga) {
        this.lechuga = lechuga;
    }

    public boolean isTomate() {
        return tomate;
    }

    public void setTomate(boolean tomate) {
        this.tomate = tomate;
    }

    public boolean isCebolla() {
        return cebolla;
    }

    public void setCebolla(boolean cebolla) {
        this.cebolla = cebolla;
    }

    public boolean isTocineta() {
        return tocineta;
    }

    public void setTocineta(boolean tocineta) {
        this.tocineta = tocineta;
    }

    public boolean isSalsaEspecial() {
        return salsaEspecial;
    }

    public void setSalsaEspecial(boolean salsaEspecial) {
        this.salsaEspecial = salsaEspecial;
    }

    public boolean isDobleCarne() {
        return dobleCarne;
    }

    public void setDobleCarne(boolean dobleCarne) {
        this.dobleCarne = dobleCarne;
    }

    public boolean isPepinillos() {
        return pepinillos;
    }

    public void setPepinillos(boolean pepinillos) {
        this.pepinillos = pepinillos;
    }
}