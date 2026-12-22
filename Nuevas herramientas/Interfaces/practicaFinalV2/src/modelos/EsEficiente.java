package modelos;

import java.util.ArrayList;
import java.util.List;

public interface EsEficiente {
    public boolean esEficiente();


    default String etiqueta(){
        return esEficiente() ? "Eficiente" : "No eficiente";
    } 

    static List<Repartidor> filtrarEficientes(List<Repartidor> repartidores) {

        List<Repartidor> eficientes = new ArrayList<>();

        for (Repartidor r: repartidores) {
            if (r.esEficiente()){
                eficientes.add(r);
            }
        }

        return eficientes;

    }
}
