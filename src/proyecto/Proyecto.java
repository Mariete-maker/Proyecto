/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto;

/**
 *
 * @author usumaniana
 */
import proyecto.Instalacion.Instalacion;
import proyecto.Instalacion.Instalacion.TipoInstalacion;


public class Proyecto {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Instalacion padel1 = new Instalacion("Pista 1", TipoInstalacion.PADEL, 12);
        System.out.println(padel1);
       Instalacion padel2 = new Instalacion(padel1);
        System.out.println(padel2);
    }
    
}
