package testes_tecnicos;

import java.util.Scanner;

public class CifraDeCesarSimples {

    public static String cifraCesar(String texto, int deslocamento) {

        String resultado = ""; // Armazena o texto criptografado

        for (int posicao = 0; posicao < texto.length(); posicao++) { // Percorre cada posição da String, começando da posição 0 -> O laço continua enquanto a posição for menor que o tamanho do texto -> A cada repetição, a variável posicao é incrementada em 1 para acessar a próxima letra
            char letra = texto.charAt(posicao);// charat = Método que retorna o caractere que está em uma posição específica da String
            char novaLetra = (char) (letra + deslocamento);//Soma o deslocamento ao código da letra e converte o resultado para um novo caractere
            resultado += novaLetra;
        }

        return resultado;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o texto: ");
        String texto = scanner.nextLine();

        System.out.print("Digite o deslocamento: ");
        int deslocamento = scanner.nextInt();

        String resultado = cifraCesar(texto, deslocamento);

        System.out.println("Texto cifrado: " + resultado);

        scanner.close();
    }
}