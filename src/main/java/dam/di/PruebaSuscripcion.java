/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dam.di;

/**
 *
 * @author probr
 */
public class PruebaSuscripcion {

    public static void main(String[] args) {
        //creo una suscripcion para probarla
        Suscripcion s = new Suscripcion("juan_perez", "Netflix", 21, 12.99, "Mensual", "Tarjeta", true);
       //la imprimo
        System.out.println(s);
        
        //cambio el precio mensual a 15.99
        s.setPrecioMensual(15.99);
        //cambio tambien que avisar renovacion sea false
        s.setAvisarRenovacion(false);
        //y hago un print de el nuevo precio y el avisar establecidos antes
        System.out.println("Nuevo precio: " + s.getPrecioMensual()
                + " · ¿Avisar? " + s.isAvisarRenovacion());
    }
}
