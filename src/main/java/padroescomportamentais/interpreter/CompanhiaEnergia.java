package padroescomportamentais.interpreter;

public class CompanhiaEnergia {

    public static String formula = "consumo * 0.8 + 15";

    public static double calcularConta(double consumo) {
        String expressao;
        expressao = formula.replace("consumo", Double.toString(consumo));
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas(expressao);
        return interpretador.interpretar();
    }
}
