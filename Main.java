public class Main {
	public static boolean verificacaoMaioridade(int idade) {
		if (idade >= 18) {
			return true;
		}
		return false;
	}

	public static int fatorial(int numero) {
		int acumulador = numero;
		for (int i = numero - 1; i > 1; i--) {
			acumulador *= i;
		}

		return acumulador;
	}

	public static void maiorEMenorNumero(double[] listaNumeros) {
		double maior = listaNumeros[0];
		double menor = listaNumeros[0];
		for (double n : listaNumeros) {
			if (n > maior) {
				maior = n;
			}
			if (n < menor) {
				menor = n;
			}
		}

		System.out.println("Maior: " + maior);
		System.out.println("Menor: " + menor);
	}

	public static int contarImpares(int inicio, int fim) {
		int numeroImpares = 0;
		while (inicio <= fim) {
			if (inicio % 2 != 0) {
				numeroImpares++;
			}
			inicio++;
		}

		return numeroImpares;
	}

	public static void main(String[] args) {
		Produto produto = new Produto("Caixa de bombom", 11.5, 20);
		Aluno aluno = new Aluno("José", 6);
		double[] listaNumeros = { 1, 2, 4, 7, 9, 15, 62, 89, 52, 16, 27, 75, 167, 617, 361, 531, 1999 };
		ContaBancaria contaBancaria = new ContaBancaria("1516164357357", 1178);
		System.out.println("Saldo da conta bancária: " + contaBancaria.consultarSaldo());

		System.out.println("De maior: " + verificacaoMaioridade(19));

		produto.mostrar();
		System.out.println("Valor total em estoque: " + produto.precoTotal());
		System.out.println("Fatorial: " + fatorial(6));
		System.out.println("Aluno aprovado: " + aluno.aprovado());
		aluno.situacao();

		maiorEMenorNumero(listaNumeros);
		Menu menu = new Menu();
		System.out.println("Contar numeros impares: " + contarImpares(0, 5));

		// menu.executar(contaBancaria);
		System.out.println("Operação: " + Calculadora.dividir(1, 2));

	}
}