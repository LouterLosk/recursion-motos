public class Moto {
    private String marca;
    private int cc;
    private float precio;
    private int anio;

    public Moto(String marca, int cc, float precio, int anio) {
        this.marca = marca;
        this.cc = cc;
        this.precio = precio;
        this.anio = anio;
    }

    public Moto() {
    }

//sds
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getCc() {
        return cc;
    }

    public void setCc(int cc) {
        this.cc = cc;
    }

    public float getPrecio() {
        return precio;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    @Override
    public String toString() {
        return "Moto " +
                "marca: '" + marca+
                ", cc: " + cc +
                ", precio: " + precio +
                ", anio: " + anio;
    }
}
