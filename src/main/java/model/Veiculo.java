package model;

import java.util.Scanner;

public class Veiculo {
    private int peso;
    private int velocMax;
    private float preco;

    public Veiculo() {
        this(0, 0, 0.0f);
    }

    public Veiculo(int peso, int velocMax, float preco) {
        this.peso = peso;
        this.velocMax = velocMax;
        this.preco = preco;
    }

    public void setPeso(int peso) {
        this.peso = peso;
    }

    public void setVelocMax(int velocMax) {
        this.velocMax = velocMax;
    }

    public void setPreco(float preco) {
        this.preco = preco;
    }

    public int getPeso() {
        return peso;
    }

    public int getVelocMax() {
        return velocMax;
    }

    public float getPreco() {
        return preco;
    }

    public void lerDados(Scanner sc) {
        System.out.print("Peso (kg): ");
        peso = sc.nextInt();

        System.out.print("Velocidade Máxima (km/h): ");
        velocMax = sc.nextInt();

        System.out.print("Preço (R$): ");
        preco = sc.nextFloat();
    }

    public void imprimir() {
        System.out.println("Peso: " + peso + " kg");
        System.out.println("Velocidade Máxima: " + velocMax + " km/h");
        System.out.println("Preço: R$ " + preco);
    }
}