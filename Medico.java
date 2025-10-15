package Polimorfismo;

public class Medico extends ProfissionalSaude {
	String crm;

	public Medico(String nome, String especialidade, int valorConsulta, String crm) {
		super(nome, especialidade, valorConsulta);
	}

	@Override
	public void agendarConsulta() {
		System.out.println("Agendando Consulta");
	}
}
