package padroescomportamentais.interpreter;

public class Residencia {
    private double consumo;

    public double getConsumo() {
        return consumo;
    }

    public void setConsumo(double consumo) {
        this.consumo = consumo;
    }

    public double calcularConta() {
        return CompanhiaEnergia.calcularConta(this.consumo);
    }
}
