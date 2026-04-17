public abstract class Conta implements IConta {

    private int AGENCIA_PADRAO = 1;

    protected int agencia;
    protected int numero;
    protected double saldo;
    protected Cliente cliente;

    private static int SEQUENCIAL = 0;

    public Conta(Cliente cliente, double saldo) {
        this.agencia = AGENCIA_PADRAO;
        this.numero = SEQUENCIAL++;
        this.cliente = cliente;
        this.saldo = saldo;

    }

    public int getAgencia() {
        return agencia;
    }

    public int getNome() {
        return numero;
    }

    public void sacar(double valor) {
        if (saldo < -500) {
            System.out.println("Limite da conta foi excedido");
        } else {
            saldo -= valor;
        }
    }

    public void depositar(double valor) {
        saldo += valor;
    }

    public void transferir(double valor, IConta destino) {
        this.sacar(valor);
        destino.depositar(valor);
    }

    protected void ImprimirInforComuns() {
        System.out.println("Nome: " + this.cliente.getNome());
        System.out.println("Agencia: " + this.agencia);
        System.out.println("Nùmero: " + this.numero);
        System.out.println("Saldo: " + this.saldo);
    }
}
