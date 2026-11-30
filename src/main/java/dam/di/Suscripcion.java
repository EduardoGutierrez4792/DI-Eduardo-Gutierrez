/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dam.di;

/**
 *
 * @author probr
 */
public class Suscripcion {
    private String nombreUsuario;     // juan_perez
    private String nombreServicio;    // Netflix
    private int edad;                 // 21
    private double precioMensual;     // 12.99
    private String cicloPago;         // Mensual / Trimestral / Semestral / Anual
    private String metodoPago;        // Tarjeta / PayPal / Bizum
    private boolean avisarRenovacion; // sí / no

    public Suscripcion(String nombreUsuario, String nombreServicio, int edad, double precioMensual, String cicloPago, String metodoPago, boolean avisarRenovacion) {
        this.nombreUsuario = nombreUsuario;
        this.nombreServicio = nombreServicio;
        this.edad = edad;
        this.precioMensual = precioMensual;
        this.cicloPago = cicloPago;
        this.metodoPago = metodoPago;
        this.avisarRenovacion = avisarRenovacion;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getNombreServicio() {
        return nombreServicio;
    }

    public void setNombreServicio(String nombreServicio) {
        this.nombreServicio = nombreServicio;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getPrecioMensual() {
        return precioMensual;
    }

    public void setPrecioMensual(double precioMensual) {
        this.precioMensual = precioMensual;
    }

    public String getCicloPago() {
        return cicloPago;
    }

    public void setCicloPago(String cicloPago) {
        this.cicloPago = cicloPago;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public boolean isAvisarRenovacion() {
        return avisarRenovacion;
    }

    public void setAvisarRenovacion(boolean avisarRenovacion) {
        this.avisarRenovacion = avisarRenovacion;
    }

    @Override
    public String toString() {
        return "Suscripcion{" + "nombreUsuario=" + nombreUsuario + ", nombreServicio=" + nombreServicio + ", edad=" + edad + ", precioMensual=" + precioMensual + ", cicloPago=" + cicloPago + ", metodoPago=" + metodoPago + ", avisarRenovacion=" + avisarRenovacion + '}';
    }
    
}
