public class Aluno {
	String nome;
	double nota;

	public boolean aprovado() {
		return nota >= 7;
	}

	public void situacao() {
		if (nota >= 9.5) {
			System.out.println("A+");
			return;
		}
		if (nota >= 9) {
			System.out.println("A");
			return;
		}
		if (nota >= 8.5) {
			System.out.println("B");
			return;
		}
		if (nota >= 8) {
			System.out.println("C");
			return;
		}
		if (nota >= 7.5) {
			System.out.println("D");
			return;
		}
		if (nota >= 7) {
			System.out.println("E");
			return;
		}
		System.out.println("F");
	}

	public Aluno(String nome, double nota) {
		this.nome = nome;
		this.nota = nota;
	}
}
