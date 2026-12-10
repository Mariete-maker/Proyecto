/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.Reserva;

import java.time.LocalDate;
import java.time.LocalTime;
import proyecto.Instalacion.Instalacion;

/**
 *
 * @author usumaniana
 */
public class ReservaSocio extends Reserva {
    
    private int numeroSocio;

    public ReservaSocio(String codigo, String nombreCliente, Instalacion instalacion, LocalDate fecha, LocalTime horaInicio, int duracion, int numeroSocio) {
        super(codigo, nombreCliente, instalacion, fecha, horaInicio, duracion);
        this.numeroSocio = numeroSocio;
    }
    
   public int getNumeroSocio(){
       return numeroSocio;
   }
   
   @Override    
   public void mostrarInformacion(){
       super.mostrarInformacion();
       System.out.println("Número de socio: " + numeroSocio);
   }

    @Override
    public double calcularPrecio(){
        // TODO: aplicar descuento de socio en futuras versiones
        return super.calcularPrecio();
    }

}
