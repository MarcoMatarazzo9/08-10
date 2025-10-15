package Polimorfismo;

public class Fisioterapeuta extends ProfissionalSaude {
	String crefito;

	public Fisioterapeuta(String nome, String especialidade, int valorConsulta, String crefito) {
		super(nome, especialidade, valorConsulta);
	}

	@Override
	public void agendarConsulta() {
		System.out.println("Agendando Consulta");
	}
}
