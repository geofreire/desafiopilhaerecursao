public class ConversorBinarioDecimal {
//questao3
    public static void main(String[] args) {
        String binario1 = "1110011"; 
        String binario2 = "01010011"; 
        String binario3 = "101100"; 
        
        System.out.println("o binário " + binario1 + " convertido é: " + binarioParaDecimal(binario1));
        System.out.println("o binário " + binario2 + " convertido é: " + binarioParaDecimal(binario2));
        System.out.println("o binário " + binario3 + " convertido é: " + binarioParaDecimal(binario3));
    }

    public static long binarioParaDecimal(String binario) {
        if (binario == null || binario.isEmpty()) {
            return 0;
        }
        return binarioParaDecimalRecursivo(binario, 0);
    }

    private static long binarioParaDecimalRecursivo(String binario, int peso) {
        if (binario.isEmpty()) {
            return 0;
        }

        int ultimoIndice = binario.length() - 1;
        char digitoChar = binario.charAt(ultimoIndice);
        int digitoValor = Character.getNumericValue(digitoChar); 
        long valorParcial = digitoValor * (long) Math.pow(2, peso);

        String subBinario = binario.substring(0, ultimoIndice);

        return valorParcial + binarioParaDecimalRecursivo(subBinario, peso + 1);
    }
}