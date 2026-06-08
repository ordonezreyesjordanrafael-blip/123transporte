package com.mycompany.transportevehiculo;

public class Moto extends Vehiculo {

    public Moto() {
    }

    public Moto(float velocidad, float tiempo, float eficiencia) {
        super(velocidad, tiempo, eficiencia);
    }
    
    @Override
    public void transportar(){
        System.out.println("La moto transporta productos pequeños rapidamente en areas urbanas");
    }
}
