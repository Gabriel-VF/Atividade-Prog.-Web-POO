public class Retangulo {
	double largura;
	double altura;

	public Retangulo(double largura, double altura) {
		this.largura = largura;
		this.altura = altura;
	}

	public double area() {
		return largura * altura;
	}

	public double perimetro() {
		return largura * 2 + altura * 2;
	}
}
