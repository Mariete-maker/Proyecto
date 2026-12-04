/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.Instalacion;

/**
 *
 * @author usumaniana
 */
public class Instalacion {

    private static int numeroInstalaciones = 0;
    private static final double IVA = 0.21;

    private String nombre;
    private int PrecioHora;
    private boolean Disponible;
    private TipoInstalacion tipo;

    public Instalacion(String nombre, int PrecioHora, boolean Disponible, TipoInstalacion tipo) {
        this.nombre = nombre;
        this.PrecioHora = PrecioHora;
        this.Disponible = Disponible;
        this.tipo = tipo;
        numeroInstalaciones++;
    }

    public Instalacion(String nombre, TipoInstalacion tipo, int PrecioHora) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.PrecioHora = PrecioHora;
        this.Disponible = true;
    }
    public Instalacion (Instalacion otra){
        this.nombre = otra.nombre;
        this.PrecioHora = otra.PrecioHora;
        this.Disponible = otra.Disponible;
        this.tipo = otra.tipo;
                
                
                
                
                }

    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio por hora: " + PrecioHora);
        System.out.println("¿Esta disponible?: " + Disponible);
        System.out.println("¿Que tipo quieres?: " + tipo);

    }

    public double calcularPrecio(int horas) {

        double valor = (PrecioHora * horas) * (1 + IVA);
        return valor;
    }

    public void cambiarDisponibilidad(boolean disponible) {
        this.Disponible = disponible;
    }

    public enum TipoInstalacion {
        PADEL,
        TENIS,
        FUTBOL
    }

    public static int numeroInstalaciones() {
        return numeroInstalaciones++;
    }

    public static int getnumeroInstalaciones() {
        return numeroInstalaciones;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPrecioHora() {
        return PrecioHora;
    }

    public void setPrecioHora(int PrecioHora) {
        this.PrecioHora = PrecioHora;
        if (PrecioHora > 0) {
            System.out.println("Cobrado");
        } else {
            System.out.println("NO se ha podido cobrar porque es un numero negativo");

        }
    }

    public boolean getDisponible() {
        return Disponible;
    }

    public void setDisponible(boolean Disponible) {
        this.Disponible = Disponible;
    }

    @Override
    public String toString() {
        return "Instalacion" + "nombre= " + nombre + ", PrecioHora= " + PrecioHora + ", Disponible= " + Disponible + ", tipo= " + tipo ;
    }

}
