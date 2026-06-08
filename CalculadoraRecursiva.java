public class CalculadoraRecursiva {

    public static double potencia(double base, int exp) {
        if (exp == 0) return 1;                  
        return base * potencia(base, exp - 1);
    }
}