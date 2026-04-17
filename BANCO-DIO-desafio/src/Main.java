
public class Main {
    public static void main(String[] args) {
        Cliente Geovane = new Cliente();
        Geovane.setNome("Geovane");
        Conta cc = new ContaCorrente(Geovane, 0);

        Conta poupanca = new ContaPoupanca(Geovane, 1000, 6);
        poupanca.transferir(200, cc);

        cc.imprimirExtrato();
        poupanca.imprimirExtrato();
    }
}
