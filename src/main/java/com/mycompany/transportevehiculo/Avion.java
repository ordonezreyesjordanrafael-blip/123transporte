package com.mycompany.transportevehiculo;

public class Avion extends Vehiculo {

    public Avion() {
    }

    public Avion(float velocidad, float tiempo, float eficiencia) {
        super(velocidad, tiempo, eficiencia);
    }
    
    @Override
    public void transportar(){
        System.out.println("El avion transporta productos grandes o internacionales de forma rapida por aire");
    }
}
