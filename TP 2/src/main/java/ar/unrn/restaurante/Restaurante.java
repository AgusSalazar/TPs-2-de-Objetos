package ar.unrn.restaurante;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class Restaurante {
    // El restaurante posee diez mesas, con diferente capacidad
    List<Mesa> mesas;


    public Restaurante(RegistroDePago registro){
        mesas = new ArrayList<>();
        this.inicializarMesas(registro);
    }

    public void inicializarMesas( RegistroDePago registro){
        for(int i=1; i<=10; i++){
            int capacidad = ThreadLocalRandom.current().nextInt(2, 7);
            this.mesas.add(new Mesa(i, capacidad, registro));
        }
    }

    public Mesa buscarMesa(int nro) {
        return mesas.stream().filter(m -> m.getNro() == nro).findFirst().orElseThrow(()-> new IllegalArgumentException("La mesa " + nro + " no existe"));
    }
}
