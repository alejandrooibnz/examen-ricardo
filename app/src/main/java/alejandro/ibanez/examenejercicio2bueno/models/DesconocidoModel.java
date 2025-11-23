package alejandro.ibanez.examenejercicio2bueno.models;

import java.io.Serializable;

public class DesconocidoModel implements Serializable {
    // ==========================================
    // 🎯 EN EL EXAMEN: Sustituir estos atributos
    // por los que te indiquen (ej: titulo, autor, año)
    // ==========================================
    private String atributo1;
    private String atributo2;
    private int atributo3;

    // Constructor
    public DesconocidoModel(String atributo1, String atributo2, int atributo3) {
        this.atributo1 = atributo1;
        this.atributo2 = atributo2;
        this.atributo3 = atributo3;
    }

    // Getters
    public String getAtributo1() {
        return atributo1;
    }

    public String getAtributo2() {
        return atributo2;
    }

    public int getAtributo3() {
        return atributo3;
    }

    // Setters
    public void setAtributo1(String atributo1) {
        this.atributo1 = atributo1;
    }

    public void setAtributo2(String atributo2) {
        this.atributo2 = atributo2;
    }

    public void setAtributo3(int atributo3) {
        this.atributo3 = atributo3;
    }

    @Override
    public String toString() {
        return "DesconocidoModel{" +
                "atributo1='" + atributo1 + '\'' +
                ", atributo2='" + atributo2 + '\'' +
                ", atributo3=" + atributo3 +
                '}';
    }
}
