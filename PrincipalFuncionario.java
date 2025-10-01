package Heranca;

public class PrincipalFuncionario {

	public static void main(String[] args) {
		
		Funcionario funcionario = new Funcionario("Victor", "745.435.983-63", "supervisor", "Departamento principal", 3200);
		System.out.println("Funcionario:");
		System.out.println("Nome: " + funcionario.getNome());
		System.out.println("Cpf: " + funcionario.getCpf());
		System.out.println("Cargo: " + funcionario.getCargo());
		System.out.println("Departamento: " + funcionario.getDepartamento());
		System.out.println("Salário :" + funcionario.getSalario());
		
		// Criando um atendente
		
		
		Atendente Atendente = new Atendente ("Victor", "757.375.946-63", "Atendente", "departamento secundário", 1700, );
		System.out.println("\nFuncionario Atendente:");
		System.out.println("Nome: " + Atendente.getNome());
		System.out.println("Cpf: " + Atendente.getCpf());
		System.out.println("Cargo: " + Atendente.getCargo());
		System.out.println("Departamento: " + Atendente.getDepartamento());
		System.out.println("Salário R$:" + Atendente.getSalario());
		System.out.println("Ajuda de custo: " + Atendente.getAjudadecusto());
		
		// Criando um gerente
		
		
		Gerente Gerente = new Gerente("Victor", "745.665.385-63", "Gerente", "departamento terciário", 4500, "Férias remuneradas");
		System.out.println("\nFuncionario Gerente:");
		System.out.println("Nome: " + Gerente.getNome());
		System.out.println("Cpf: " + Gerente.getCpf());
		System.out.println("Cargo: " + Gerente.getDepartamento());
		System.out.println("Salário:" + Gerente.getSalario());
		System.out.println("Beneficios: " + Gerente.getBeneficios());
		System.out.println("Premiação:" + Gerente.getPremiacao());
		}
		



	}


