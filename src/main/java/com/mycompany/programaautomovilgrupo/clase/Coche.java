
package com.mycompany.programaautomovilgrupo.clase;

import com.mycompany.programaautomovilgrupo.enumeraciones.TipoCoche;
import com.mycompany.programaautomovilgrupo.enumeraciones.TipoColor;
import com.mycompany.programaautomovilgrupo.enumeraciones.TipoCombustible;


public class Coche {
        // Atributos
    private String marca;
    private int modelo; // Año de fabricación
    private double motor; // Volumen en litros
    private TipoCombustible tipoCombustible;
    private TipoCoche tipoCoche;
     private TipoColor tipoColor;
    private int nPuertas;
    private int cAsientos;
    private double vMax; // Velocidad máxima en km/h
    private double vActual; // Velocidad actual en km/h

    // Constructor
    
    public Coche(String marca, int modelo, double motor, TipoCombustible tipoCombustible, TipoCoche tipoCoche, TipoColor tipoColor, int nPuertas, int cAsientos, double vMax, double vActual) {
        this.marca = marca;
        this.modelo = modelo;
        this.motor = motor;
        this.tipoCombustible = tipoCombustible;
        this.tipoCoche = tipoCoche;
        this.tipoColor = tipoColor;
        this.nPuertas = nPuertas;
        this.cAsientos = cAsientos;
        this.vMax = vMax;
        this.vActual = vActual;
    }
    
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getModelo() {
        return modelo;
    }

    public void setModelo(int modelo) {
        this.modelo = modelo;
    }

    public double getMotor() {
        return motor;
    }

    public void setMotor(double motor) {
        this.motor = motor;
    }

    public TipoCombustible getTipoCombustible() {
        return tipoCombustible;
    }

    public void setTipoCombustible(TipoCombustible tipoCombustible) {
        this.tipoCombustible = tipoCombustible;
    }

    public TipoCoche getTipoCoche() {
        return tipoCoche;
    }

    public void setTipoCoche(TipoCoche tipoCoche) {
        this.tipoCoche = tipoCoche;
    }
    
    public TipoColor getTipoColor() {
        return tipoColor;
    }

    public void setTipoColor(TipoColor tipoColor) {
        this.tipoColor = tipoColor;
    }

    public int getnPuertas() {
        return nPuertas;
    }

    public void setnPuertas(int nPuertas) {
        this.nPuertas = nPuertas;
    }

    public int getcAsientos() {
        return cAsientos;
    }

    public void setcAsientos(int cAsientos) {
        this.cAsientos = cAsientos;
    }

    public double getvMax() {
        return vMax;
    }

    public void setvMax(double vMax) {
        this.vMax = vMax;
    }

    public double getvActual() {
        return vActual;
    }

    
    public void setvActual(double vActual) {
        this.vActual = vActual;
       
    }
    // Métodos del vehículo
    public void acelerar(double v) {
        double nuevaVelocidad = vActual + v;
        if (nuevaVelocidad > vMax) {
            vActual = vMax; // Se acelera hasta la máxima
            System.out.println("No se puede superar la velocidad máxima de " + vMax + " km velocidad actual" + vActual + " km");
        } else {
            vActual = nuevaVelocidad;
            System.out.println("Velocidad actual tras acelerar: " + vActual + " km");
        }
    }

    public void desacelerar(double v) {
        double nuevaVelocidad = vActual - v;
        if (nuevaVelocidad < 0) {
            vActual = 0; // Se desacelera hasta 0, no a velocidad negativa.
            System.out.println("No se puede desacelerar a una velocidad negativa. Velocidad actual: " + vActual + " km/h.");
        } else {
            vActual = nuevaVelocidad;
            System.out.println("Velocidad actual tras desacelerar: " + vActual + " km/h.");
        }
    }
    public void frenar() {
        vActual = 0;
        System.out.println(" Velocidad actual: " + vActual + " km.");
    }

    // Calcular tiempo estimado de llegada
    public double tiempoEstimadoLlegada(double distanciaKm) {
        if (vActual <= 0) {
            System.out.println("velocidad en 0 no se puede calcular el tiempo de llegada.");
            return -1; 
        }
        return distanciaKm / vActual;
    }

    // Mostrar valores de los atributos
    public void imprimirAtributos() {
        System.out.println(" imprimir atributos");
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Motor: " + motor + " litros");
        System.out.println("Combustible: " + tipoCombustible);
        System.out.println("Tipo coche: " + tipoCoche);
        System.out.println("Color: " + tipoColor);
        System.out.println("Numero de Puertas: " + nPuertas);
        System.out.println("Cantidad de Asientos: " + cAsientos);
        System.out.println("Velocidad maxima: " + vMax + " km");
        System.out.println("Velocidad cctual: " + vActual + " km");
    }
}
