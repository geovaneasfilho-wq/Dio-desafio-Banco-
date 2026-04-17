public class ContaCorrente extends Conta {
    public ContaCorrente(Cliente cliente, double saldo) {
        super(cliente, saldo);
    }

    public void imprimirExtrato() {
        System.out.println("Extrato conta corrente === ");
        super.ImprimirInforComuns();
    }

    public void transferir(double valor, IConta contaDestino) {

    }
}
