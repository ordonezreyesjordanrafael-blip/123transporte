package com.mycompany.transportevehiculo;

import Transporte.DaoVehiculo;

public abstract class Vehiculo implements DaoVehiculo {
   
    private float velocidad;
    private float tiempo;
    private float eficiencia;

    public Vehiculo() {
    }

    public Vehiculo(float velocidad, float tiempo, float eficiencia) {
        this.velocidad = velocidad;
        this.tiempo = tiempo;
        this.eficiencia = eficiencia;
    }

    public float getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(float velocidad) {
        this.velocidad = velocidad;
    }

    public float getTiempo() {
        return tiempo;
    }

    public void setTiempo(float tiempo) {
        this.tiempo = tiempo;
    }

    public float getEficiencia() {
        return eficiencia;
    }

    public void setEficiencia(float eficiencia) {
        this.eficiencia = eficiencia;
    }
    
    
    //Sobrecarga de metodos
    @Override
    public float calcularDistancia(float velocidad){
        return velocidad * 1;
    }
    
    @Override
    public float calcularDistancia(float velocidad, float tiempo){
        return velocidad * tiempo;
    }
    
    @Override
    public float calcularDistancia(float velocidad, float tiempo, float eficiencia){
        return velocidad * tiempo * eficiencia;
    }
    
    @Override
    public abstract void transportar();
}
