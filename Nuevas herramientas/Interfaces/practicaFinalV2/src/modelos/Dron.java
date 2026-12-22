package modelos;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class Dron extends Repartidor{
    final boolean esAutonomo;
    private BigDecimal precioPorKm;
    private BigDecimal costoFijoSeguro;

    public Dron(int id, String patenteIdentificador, int capacidadPedidosMax, boolean esAutonomo, BigDecimal precioPorKm, BigDecimal costoFijoSeguro) throws ExceptionRepartidorMenorCero {
        super(id, patenteIdentificador, capacidadPedidosMax);
        costoFijoSeguro = Objects.requireNonNull(costoFijoSeguro, "El costo fijo del seguro no puede ser null");
        precioPorKm = Objects.requireNonNull(precioPorKm, "El precio por km no puede ser null");
        this.esAutonomo = esAutonomo;
        setPrecioPorKm(precioPorKm);
        setCostoFijoSeguro(costoFijoSeguro);
    }

    public BigDecimal getPrecioPorKm() {
        return precioPorKm;
    }

    public void setPrecioPorKm(BigDecimal precioPorKm)throws ExceptionRepartidorMenorCero {
        if (precioPorKm.compareTo(BigDecimal.ZERO) > 0) {
            this.precioPorKm = precioPorKm;
        } else {
            throw new ExceptionRepartidorMenorCero("El precio por km no puede ser negativo o igual a zero.");
        }
    }

    public boolean isEsAutonomo() {
        return esAutonomo;
    }

    public BigDecimal getCostoFijoSeguro() {
        return costoFijoSeguro;
    }

    public void setCostoFijoSeguro(BigDecimal costoFijoSeguro)throws ExceptionRepartidorMenorCero {
        if (costoFijoSeguro.compareTo(BigDecimal.ZERO) >= 0) {
            this.costoFijoSeguro = costoFijoSeguro;
        } else {
            throw new ExceptionRepartidorMenorCero("El costo fijo del seguro no puede ser negativo.");
        }
    }

    @Override
    public BigDecimal calcularCosto(BigDecimal kmRecorridos){
        Objects.requireNonNull(kmRecorridos, "Los km recorridos no pueden ser null");

        BigDecimal costo = kmRecorridos.multiply(precioPorKm);
        BigDecimal total = costo.add(costoFijoSeguro);
        return total.setScale(2, RoundingMode.HALF_UP);
    }


    @Override
    public boolean esEficiente(){
        return (this.costoFijoSeguro.compareTo(new BigDecimal("700")) < 0 && this.precioPorKm.compareTo(new BigDecimal("100")) <= 0);
    }

    @Override
    public String etiqueta() {
        return "Lo modifique para probar";
    }
}
