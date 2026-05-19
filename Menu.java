import java.util.Scanner;

public class Menu {
	public void executar(ContaBancaria contaBancaria) {
		Scanner scanner = new Scanner(System.in);
		double valor;
		String numero = "";
		String operacao = "";
		boolean rodando = true;
		;

		while (rodando) {
			System.out.print("Operação a fazer: ");
			operacao = scanner.nextLine();
			switch (operacao) {
				case "sacar":
					System.out.print("Valor: ");
					valor = scanner.nextDouble();
					scanner.nextLine(); // Limpa buffer
					try {
						contaBancaria.sacar(valor);
					} catch (SaldoInsuficienteException e) {
						e.printStackTrace();
					} catch (ValorInvalidoException e) {
						e.printStackTrace();
					}
					break;
				case "consultar":
					System.out.println("Saldo: " + contaBancaria.consultarSaldo());
					break;
				case "atualizar":
					System.out.print("Valor: ");
					valor = scanner.nextDouble();
					contaBancaria.saldo = valor;
					scanner.nextLine();
					break;
				case "cadastrar":
					System.out.print("Numero da nova conta: ");
					numero = scanner.nextLine();
					contaBancaria.numero = numero;
					System.out.print("Saldo da nova conta: ");
					valor = scanner.nextDouble();
					contaBancaria.saldo = valor;
					scanner.nextLine();
					break;
				case "excluir":
					contaBancaria.numero = null;
					contaBancaria.saldo = 0;
					break;
				case "sair":
					rodando = false;
					break;
				default:
					System.out.println("Operação inválida");
					continue;
			}
			if (!rodando) {
				break;
			}
			System.out.println();
		}
		scanner.close();
	}
}
