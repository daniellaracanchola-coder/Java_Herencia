/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author danie
 */
public class Camioneta extends PadreVehiculo {
    private static final float CARGA_MAXIMA = 200.0f;

    public Camioneta(String marca, int modelo, int puertas, int asientos, String color, String interior, boolean clima, int transmision, char combustible, int plazasExtra, boolean tienePantalla) {
        super(marca, modelo, puertas, asientos, color, interior, clima, transmision, combustible);
    }

    public void cargar(float carga) {
        if (carga > CARGA_MAXIMA) {
            System.out.println("Sobrepasa el limite de carga");
        } else {
            System.out.println("Camioneta con carga");
        }
    }
}
