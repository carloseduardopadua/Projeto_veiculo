package model;

import java.util.Scanner;

public class CarroPasseio extends Veiculo {
    private String cor;
    private String modelo;

    public CarroPasseio() {
        super();
        this.cor = "";
        this.modelo = "";
    }

    public CarroPasseio(int peso, int velocMax, float preco, String cor, String modelo) {
        super(peso, velocMax, preco);
        this.cor = cor;
        this.modelo = modelo;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getCor() {
        return cor;
    }

    public String getModelo() {
        return modelo;
    }

    public void lerDados(Scanner sc) {
        super.lerDados(sc);

        System.out.print("Cor: ");
        cor = sc.next();

        System.out.print("Modelo: ");
        modelo = sc.next();
    }

    public void imprimir() {
        super.imprimir();
        System.out.println("Cor: " + cor);
        System.out.println("Modelo: " + modelo);
    }
}