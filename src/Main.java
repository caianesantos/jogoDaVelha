import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char jogadorAtual = 'X';
        boolean jogoAtivo = true;

        while(jogoAtivo) {
            exibirTabuleiro();
            System.out.println("Jogador " + jogadorAtual + " escolha uma linha (1-3): ");
            int linha = sc.nextInt();
            System.out.println("Jogador " + jogadorAtual + " escolha uma coluna (1-3): ");
            int coluna = sc.nextInt();
            if (linha < 1 || linha > 3 || coluna < 1 || coluna > 3) {
                System.out.println("Posição inválida. Escolha de 1 a 3.");
                continue;
            }
            if(tabuleiro[linha-1][coluna-1] == ' ') {
                tabuleiro[linha - 1][coluna-1] = jogadorAtual;
                if (verificarVitoria(jogadorAtual)) {
                    exibirTabuleiro();
                    System.out.println("Vitória do jogador " + jogadorAtual + ".");
                    jogoAtivo = false;
                }

                else if (verificarEmpate(jogadorAtual)) {
                    exibirTabuleiro();
                    System.out.println("Deu velha!");
                    jogoAtivo = false;
                }
                else{
                    jogadorAtual = (jogadorAtual == 'X') ? 'O' : 'X';
                }
            }
            else{
                System.out.println("Campo já foi preenchido. Tente novamente.");
                continue;
            }
        }
    }

    public static char tabuleiro[][] = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
    };

    public static void exibirTabuleiro() {
        for (char [] i : tabuleiro) {
            for (char j : i) {
                System.out.print("|" + j + "|");
            }
        System.out.println(" ");
        }
    }

   public static boolean verificarVitoria(char jogador){
       for(int i = 0; i <3; i++){
           if(tabuleiro[i][0]==jogador && tabuleiro[i][1]==jogador && tabuleiro[i][2]==jogador){
               return true;
           }
           else if(tabuleiro[0][i]==jogador && tabuleiro[1][i]==jogador && tabuleiro[2][i]==jogador){
               return true;
           }
           else if( tabuleiro[0][0] == jogador && tabuleiro[1][1] == jogador && tabuleiro[2][2] == jogador){
               return true;
           }
           else if(tabuleiro[2][0] == jogador && tabuleiro[1][1] == jogador && tabuleiro[0][2] == jogador){
               return true;
           }
       }
       return false;
   }

   public static boolean verificarEmpate(char jogador){
        for(char[] i: tabuleiro){
            for(char j : i){
                if(j == ' '){
                    return false;
                }
            }
        }
        return true;
   }
}
