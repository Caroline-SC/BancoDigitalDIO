
public class ContaCorrente extends Conta {
    private double limiteChequeEspecial;

	public ContaCorrente(Cliente cliente,double saldo, double limiteChequeEspecial) {
		super(cliente,saldo);
        this.limiteChequeEspecial = limiteChequeEspecial;
	}

    public double getLimiteChequeEspecial() {
        return limiteChequeEspecial;
    }

    public void setLimiteChequeEspecial(double limiteChequeEspecial) {
        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    public boolean usarChequeEspecial(double valor) {
        if (valor <= (saldo + limiteChequeEspecial)) {
            saldo -= valor;
            return true;
        }
        return false;
    }
    public double getLimiteDisponivel() {
        return Math.max(0, limiteChequeEspecial + saldo);
    }
    public boolean pagarComCheque(double valor, IConta contaDestino) {
        if (usarChequeEspecial(valor)) {
            contaDestino.depositar(valor);
            return true;
        }
        return false;
    }

	@Override
	public void imprimirExtrato() {
		System.out.println("=== Extrato Conta Corrente ===");
		super.imprimirInfosComuns();
        System.out.println(String.format("Limite Disponivel: %.2f%", getLimiteDisponivel()));
	}
	
}
