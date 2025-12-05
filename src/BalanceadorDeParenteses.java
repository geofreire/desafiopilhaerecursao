import java.util.Stack;

public class BalanceadorDeParenteses {
//questao1
    public static boolean estaBalanceada(String expressao) {
        Stack<Character> pilha = new Stack<>(); 
            for (char caractere : expressao.toCharArray()) {
                if (caractere == '(' || caractere == '[' || caractere == '{') {
                    pilha.push(caractere);
                } 

            else if (caractere == ')' || caractere == ']' || caractere == '}') {
                if (pilha.isEmpty()) {
                    return false;
                }

                char topo = pilha.pop(); 
                    if (caractere == ')' && topo != '(') {
                        return false;
                    } else if (caractere == ']' && topo != '[') {
                        return false;
                    } else if (caractere == '}' && topo != '{') {
                        return false;
                    }
                }
            }

        return pilha.isEmpty();
    }

    public static void main(String[] args) {
        String exp1 = "({[a + b] * c} - d)";      
        String exp2 = "([a + b) * c]";            
        String exp3 = "{a + [b - c]} * d";        
        String exp4 = "((a + b))";                
        String exp5 = "){a + b}(";                
        String exp6 = "((a + b)";                 

        System.out.println("Expressão \"" + exp1 + "\": " + (estaBalanceada(exp1) ? "Balanceada" : "NÃO Balanceada"));
        System.out.println("Expressão \"" + exp2 + "\": " + (estaBalanceada(exp2) ? "Balanceada" : "NÃO Balanceada"));
        System.out.println("Expressão \"" + exp3 + "\": " + (estaBalanceada(exp3) ? "Balanceada" : "NÃO Balanceada"));
        System.out.println("Expressão \"" + exp4 + "\": " + (estaBalanceada(exp4) ? "Balanceada" : "NÃO Balanceada"));
        System.out.println("Expressão \"" + exp5 + "\": " + (estaBalanceada(exp5) ? "Balanceada" : "NÃO Balanceada"));
        System.out.println("Expressão \"" + exp6 + "\": " + (estaBalanceada(exp6) ? "Balanceada" : "NÃO Balanceada"));
    }
}