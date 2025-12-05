public class FatorialRecursivo {
//questao2
    public static void main(String[] args) {
        int numero = 5;
        try {
            long resultado = calcularFatorial(numero);
            System.out.println("O fatorial de " + numero + " é: " + resultado);

            numero = 7;
            resultado = calcularFatorial(numero);
            System.out.println("O fatorial de " + numero + " é: " + resultado);

            numero = 0;
            resultado = calcularFatorial(numero);
            System.out.println("O fatorial de " + numero + " é: " + resultado);

            numero = -4;
            
        } catch (IllegalArgumentException e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }

    public static long calcularFatorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        } 
       
        if (n < 0) {
            throw new IllegalArgumentException("O fatorial não é definido para números negativos.");
        }
        return n * calcularFatorial(n - 1);
    }
}