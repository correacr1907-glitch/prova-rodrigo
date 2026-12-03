/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Aluno
 */
public class ContaCorrente extends conta {
    private static final double TAXA_MANUTENCAO = 15.00;

    public ContaCorrente(double saldoInicial) {
        super(saldoInicial);
    }

    @Override
    public void fecharMes() {
        saldo -= TAXA_MANUTENCAO;
    }
}
