package principal;

import java.util.Scanner;
import model.*;

public class Projeto_veiculo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== VEICULO ===");
        Veiculo v = new Veiculo();
        v.lerDados(sc);
        v.imprimir();

        System.out.println("\n=== CARRO DE PASSEIO ===");
        CarroPasseio cp = new CarroPasseio();
        cp.lerDados(sc);
        cp.imprimir();

        System.out.println("\n=== CAMINHÃO ===");
        Caminhao c = new Caminhao();
        c.lerDados(sc);
        c.imprimir();

        sc.close();
    }
}