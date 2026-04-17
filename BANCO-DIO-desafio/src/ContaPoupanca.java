public class ContaPoupanca extends Conta {
  protected int meses;

  public int getMeses() {
    return meses;
  }

  public void setMeses(int meses) {
    this.meses = meses;
  }

  public ContaPoupanca(Cliente cliente, double saldo, int meses) {
    super(cliente, saldo);

    double taxa = 0.07;
    double montante;

    for (int mes = 1; mes <= meses; mes++) {
      montante = mes * taxa;
      double resultado = (montante + 1) * saldo;
      System.out.println(resultado);
    }
  }

  public void imprimirExtrato() {
    System.out.println("Extrato conta poupança === ");
    ImprimirInforComuns();
  }

  // public void transferir(double valor, IConta contadestino);
}