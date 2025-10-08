package Polimorfismo;

public class Principal {
	
    public static void main(String[] args) {
    	
        Funcionario honrista = new Honrista(1, "Rogerio", "15996132004", 1209, "Brasil");
       
        Funcionario jornada = new Jornada(2, "Marco", "25084855", 805, "Tatetu");
       
        Funcionario consultorPj = new ConsultorPj(3, "Luiz", "8818481818", 2301, "Sorocaba");

        
        System.out.println(honrista.calcularSalario(50,160));
        System.out.println(jornada.calcularSalario(7000,7));
        System.out.println(consultorPj.calcularSalario(5000,1));
    }
}