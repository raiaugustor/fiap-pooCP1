package br.com.fiapride.model;

public class Veiculo{

    private String motorista;
    private String placa;
    private double gasolina;

    public void adicionarGasolina(double valor) {
        if (gasolina < 0) {
            System.out.println("Não é possível sem gasolina");

            return;
        }

        this.gasolina += valor;
        System.out.println("Reabastecimento realizado! Novo valor: " + this.gasolina);
    }

    public void gastarGasolina(double gasto) {
        if (gasto <= 0) {
            System.out.println("O gasto da viagem é inválido.");

            return;
        }
        if (this.gasolina < gasto) {
            System.out.println("Sem gasolina suficiente para a corrida, indisponível para rodar.");

            return;
        }
        this.gasolina -= gasto;
        System.out.println("Gasolina restante pós viagem seráde: " + this.gasolina + "ml");
    }

    public Veiculo(String motorista, String placa) {
        this.setMotorista(motorista);
        this.setPlaca(placa);
        this.setGasolina(gasolina);
    }

    public double getGasolina() {
        return this.gasolina;
    }

    private void setGasolina(double valor) {
        if (valor >= 0) {
            this.gasolina = valor;
        } else
            System.out.println("Erro de seurança: tentativa de definir saldo negativo bloqueada!");
    }

    private void setMotorista(String motorista) {
        this.motorista = motorista;
    }

    public String getMotorista() {
        return this.motorista;
    }

    public String getPlaca() {
        return this.placa;
    }

    private void setPlaca(String placa) {
        this.placa = placa;
    }

}