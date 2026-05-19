public class ContaBancaria {
	String numero;
	double saldo;

	public ContaBancaria(String numero, double saldo) {
		this.numero = numero;
		this.saldo = saldo;
	}

	public void depositar(double valor) throws ValorInvalidoException {
		if (valor < 0) {
			throw new ValorInvalidoException("Valor de depósito não pode ser negativo");
		}
		saldo += valor;
	}

	public void sacar(double valor) throws SaldoInsuficienteException, ValorInvalidoException {
		if (saldo - valor < 0) {
			throw new SaldoInsuficienteException();
		}
		if (valor < 0) {
			throw new ValorInvalidoException("Valor de saque não pode ser negativo");
		}
		saldo -= valor;
	}

	public double consultarSaldo() {
		return saldo;
	}
}
