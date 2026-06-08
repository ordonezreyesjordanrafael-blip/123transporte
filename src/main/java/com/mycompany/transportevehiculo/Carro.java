package com.mycompany.transportevehiculo;

public class Carro extends Vehiculo {

    public Carro() {
    }

    public Carro(float velocidad, float tiempo, float eficiencia) {
        super(velocidad, tiempo, eficiencia);
    }
    
    @Override
    public void transportar(){
        System.out.println("El carro transporta productos por carretera de forma eficiente");
    }
}
