public class ContaPoupanca extends Conta {
    private double taxaRendimento;

	public ContaPoupanca(Cliente cliente,double saldo, double taxaRendimento) {
		super(cliente,saldo);
        this.taxaRendimento = taxaRendimento;
	}

    public double getTaxaRendimento() {
        return taxaRendimento;
    }

    public void setTaxaRendimento(double taxaRendimento) {
        this.taxaRendimento = taxaRendimento;
    }

    public double aplicarRendimentoMensal() {
        double rendimento = saldo * (taxaRendimento / 100);
        saldo += rendimento;
        return rendimento;
    }
	@Override
	public void imprimirExtrato() {
		System.out.println("=== Extrato Conta Poupanca ===");
		super.imprimirInfosComuns();
        System.out.println(String.format("Taxa de Rendimento: %.2f%", this.taxaRendimento));
	}
}
