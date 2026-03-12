package br.com.fiap.main;

import br.com.fiapride.model.Veiculo;

public class SistemaPrincipal {
    public static void main (String[] args) {

        System.out.println("---Sistema FiapRide---");

        Veiculo veiculo1 = new Veiculo("Carlos Alberto", "ABC-1234");
        System.out.println(">>> Reabastecimento veículo 1: ");
        veiculo1.adicionarGasolina(50);

        Veiculo veiculo2 = new Veiculo("Gabriel Magalhães","DEF-5678");
        System.out.println(">>> Recarga veículo 2:");
        veiculo2.adicionarGasolina(30);

        System.out.println("Motorista: " + veiculo1.getMotorista() + "| placa: " + veiculo1.getPlaca() + "| Gasolina: " + veiculo1.getGasolina() + "ml");
        System.out.println("Motorista: " + veiculo2.getMotorista() + "| placa: " + veiculo2.getPlaca() + "| Gasolina: " + veiculo2.getGasolina() + "ml");

        System.out.println("Viagem 1: 15.5 ml de gasolina necessário");
        veiculo1.gastarGasolina(15.5);

        System.out.println("Viagem 2: 7.5 ml de gasolina necessário");
        veiculo2.gastarGasolina(7.5);
    }
}
