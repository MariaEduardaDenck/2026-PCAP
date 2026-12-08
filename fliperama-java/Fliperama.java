/*
* Disciplina: 2026-PCAP
* Projeto   : MeuApp v5.0 - o Fliperama em Java (Aula 33)
* Autor     : Maria Eduarda Denck
* LIAC      :  Menu do Fliperama em Java: metodos que desenham, em que le um numero dentro de uma faixa, e o laco que so para no 0.
*/
import java.util.ArrayList;
import java.util.Scanner;

class Jogador {
    String apelido;
    int partidas;
}

public class Fliperama {
    static final String DONO = "MARIAA";
    static Scanner teclado = new Scanner(System.in);

    static void linha() {
        System.out.println("================================");
    }

    static void titulo(String texto) {
        linha();
        System.out.println("  " + texto);
        linha();
    }

    static int lerInteiro() {
        int numero = -1;

        if (teclado.hasNextInt()) {
            numero = teclado.nextInt();
        }
        teclado.nextLine();
        return numero;
    }

    static int lerNumero(String mensagem, int minimo, int maximo) {
        int numero;

        System.out.println(mensagem + ": ");
        numero = lerInteiro();
        while (numero < minimo || numero > maximo) {
            System.out.println("Opcao invalida! Tente denovo: "); 
            numero = lerInteiro();
        }
        return numero;
    }
    
    
    static String lerTexto(String mensagem) {
        System.out.println(mensagem + ": ");
        return teclado.nextLine();
    }

    static void cadastrar(ArrayList<jogador> jogadores) {
        jogar novo = new Jogador();

        titulo("NOVO JOGADOR");
        novo.apelido = lerTexto("Apelido");
        novo.partidas = 0;
        jogadores.add(novo);
        System.out.println("Jogador " + noov.apelido + " cadastrado.");
    }

    static void listar(ArrayList<jogador> jogadores) { 
        jogador J;
        int i, qtd = jogadores.size();

        titulo("JOGADORES CADASTRADOS");
        if (qtd == 0) {
            System.out.println("Nenhum jogador cadastrado ainda.");
        }
        for (i = 0; i < qtd; i++) {
            j= jogadores.get(i);
            System.out.println(j.apelido + " | " + " partidas");
        }
    }
    static void mostrarMenu() {
        linha();
        System.out.println("  FLIPERAMA DO " + DONO);
        linha();
        System.out.println("[1] Adivinhe o Numero");
        System.out.println("[2] Cadastrar jogador");
        System.out.println("[3] Listar jogadores");
        System.out.println("[0] Sair");
        linha();
    }

    public static void main(String[] args) {
        ArrayList<Jogador> jogadores = new ArrayList<Jogador>();
        int opcao;

        mostrarMenu();
        opcao = lerNumero("Sua escolha", 0, 3);
        while (opcao != 0) {
            if (opcao == 1) {
                System.out.println("O jogo entra na fase 3.");
            } else if (opcao == 2) {
                cadastrar(jogadores);
                System.out.println("O cadastro entra na fase 2.");
            } else {
                listar(jogadores);
                System.out.println("A lista entra na fase 2.");
            }
            mostrarMenu();
            opcao = lerNumero("Sua escolha", 0, 3);
        }

        titulo("Ate a proxima!");
    }
}