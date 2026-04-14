package model;

import java.util.Scanner;

public class Caminhao extends Veiculo {
    private int toneladas;
    private int alturaMax;
    private int comprimento;

    public Caminhao() {
        super();
        this.toneladas = 0;
        this.alturaMax = 0;
        this.comprimento = 0;
    }

    public Caminhao(int peso, int velocMax, float preco, int toneladas, int alturaMax, int comprimento) {
        super(peso, velocMax, preco);
        this.toneladas = toneladas;
        this.alturaMax = alturaMax;
        this.comprimento = comprimento;
    }

    public void setToneladas(int toneladas) {
        this.toneladas = toneladas;
    }

    public void setAlturaMax(int alturaMax) {
        this.alturaMax = alturaMax;
    }

    public void setComprimento(int comprimento) {
        this.comprimento = comprimento;
    }

    public int getToneladas() {
        return toneladas;
    }

    public int getAlturaMax() {
        return alturaMax;
    }

    public int getComprimento() {
        return comprimento;
    }

    public void lerDados(Scanner sc) {
        super.lerDados(sc);

        System.out.print("Carga máxima (toneladas): ");
        toneladas = sc.nextInt();

        System.out.print("Altura máxima: ");
        alturaMax = sc.nextInt();

        System.out.print("Comprimento: ");
        comprimento = sc.nextInt();
    }

    public void imprimir() {
        super.imprimir();
        System.out.println("Toneladas: " + toneladas);
        System.out.println("Altura Máxima: " + alturaMax);
        System.out.println("Comprimento: " + comprimento);
    }
}