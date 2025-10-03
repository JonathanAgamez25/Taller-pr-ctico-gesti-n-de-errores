package models;

public class Cliente extends Usuario {
    private int id;

    public Cliente(String nombre, int id) {
        super(nombre);
        this.id = id;
    }

    public int getId() {
        return id;
    }
}
