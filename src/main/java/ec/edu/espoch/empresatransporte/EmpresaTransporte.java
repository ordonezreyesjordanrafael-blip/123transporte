package ec.edu.espoch.empresatransporte;

import com.mycompany.transportevehiculo.Avion;
import com.mycompany.transportevehiculo.Carro;
import com.mycompany.transportevehiculo.Moto;
import com.mycompany.transportevehiculo.Vehiculo;

public class EmpresaTransporte {

    public static void main(String[] args) {
        Vehiculo carro = new Carro(100,2,1);
        Vehiculo moto = new Moto(20,3,4);
        Vehiculo avion = new Avion(50,5,5);
        
        System.out.println("TRANSPORTE DE LOS PRODUCTOS");
        carro.transportar();
        moto.transportar();
        avion.transportar();
        
        System.out.println("XX=====================================================================================XX");
        
        System.out.println("Distancia del Carro: " + carro.calcularDistancia(carro.getVelocidad()) + " Km");
        
        System.out.println("Distancia de la Moto: " + moto.calcularDistancia(moto.getVelocidad(), moto.getTiempo()) + " Km");
        
        System.out.println("Distancia del Avion: " + avion.calcularDistancia(avion.getVelocidad(), avion.getTiempo(), avion.getEficiencia()) + " Km");
    }
}
