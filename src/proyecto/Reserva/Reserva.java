/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.Reserva;

import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.time.format.DateTimeFormatter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;
import java.time.Period;
import java.time.temporal.Temporal;
import proyecto.Instalacion.Instalacion;

/**
 *
 * @author usumaniana
 */
public class Reserva {

    private String codigo;
    private String nombreCliente;
    private Instalacion instalacion;
    private LocalDate fecha;
    private LocalTime horaInicio;
    private int duracion;

    public Reserva(String codigo, String nombreCliente, Instalacion instalacion, LocalDate fecha, LocalTime horaInicio, int duracion) {
        this.codigo = codigo;
        this.nombreCliente = nombreCliente;
        this.instalacion = instalacion;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.duracion = duracion;
    }

    public Reserva(String codigo, String nombreCliente, Instalacion instalacion, LocalDate fecha) {
        this.codigo = codigo;
        this.nombreCliente = nombreCliente;
        this.instalacion = instalacion;
        this.fecha = fecha;
        LocalTime horaInicio = LocalTime.of(10, 30);
        this.duracion = 3;
    }

    public double calcularPrecio() {
        double reserva = instalacion.calcularPrecio(duracion);
        return reserva;
    }

    public void mostrarInformacion() {
        System.out.println("Codigo de la reserva: " + codigo);
        System.out.println("Nombre del cliente: " + nombreCliente);
        System.out.println("Instalacion de la reserva: " + instalacion);
        System.out.println("Fecha de la reserva: " + fecha);
        System.out.println("Hora de la reserva: " + horaInicio);
        System.out.println("Duracion de la reserva: " + duracion);
    }

    public LocalTime getHoraFin() {
        LocalTime horaFin = horaInicio.plusHours(duracion);
        return horaFin;
    }

    public boolean buscarCliente(String texto) {
        boolean cliente = nombreCliente.contains(texto);
        return cliente;
    }

    public String NombreClienteMayusculas() {
        String nombre = nombreCliente.toUpperCase();
        return nombre;

    }

    public String generarDescripcion() {
        String descripcion;
        return descripcion = "Reserva: " + codigo + ", Nombre del cliente: " + nombreCliente + ", fecha de la reserva: " + fecha + ", Hora de la reserva: " + horaInicio + ", duracion de la reserva: " + duracion + "Precio de la reserva: " + calcularPrecio();
    }

    public LocalDate getFechaFormateada() {
        LocalDate fecha = LocalDate.of(2027, 2, 10);
        return fecha;
    }

    public LocalTime getHoraFormateada() {
        LocalTime hora = LocalTime.of(12, 30);
        return hora;
    }

    public boolean esFechaFutura() {
        boolean fecha2 = fecha.isAfter(LocalDate.now());
        return fecha2;

    }

    public long calcularDiasRestantes() {
        LocalDate inicio = LocalDate.now();
        LocalDate fin = LocalDate.of(2027, 2, 10);

        long reserva = ChronoUnit.DAYS.between(inicio, fin);
        return reserva;
    }

    public long getDuracionMinutos() {
        return duracion * 60;
    }

    public LocalDateTime getFechaHoraInicio() {
      LocalDateTime fecha2 =  fecha.atTime(horaInicio);
        return fecha2;

    }

}
