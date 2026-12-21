package model;

public class Usuario {
    private int id;
    private String nombre;
    private double multasPendientes;

    public Usuario(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getMultasPendientes() {
        return multasPendientes;
    }

    public void anadirMulta(double importe) {
        multasPendientes += importe;
    }

    public void pagarMultas() {
        multasPendientes = 0;
    }

    public boolean isBloqueado() {
        return multasPendientes > 0;
    }
}
