package Polimorfismo;

public class Honrista extends Funcionario {

	public Honrista(int id, String nome, String telefone, int matricula, String endereco) {
		super(id, nome, telefone, matricula, endereco);
	}

	public double calcularSalario(double salarioHora, double horaTrabalhada) {
		double desconto = 1000;
		return salarioHora * horaTrabalhada - desconto;
	}
}