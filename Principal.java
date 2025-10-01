package Heranca;

public class Principal {

	public static void main(String[] args) {

		// Criando uma pessoa
		Pessoa pessoa = new Pessoa("João da Silva", "(11) 9999-9999");
		System.out.println("Pessoa:");
		System.out.println("nome: " + pessoa.getNome());
		System.out.println("Telefone:" + pessoa.getTelefone());

		// criando uma pessoa fisica
		PessoaFisica pessoaFisica = new PessoaFisica("João da Silva", "(11) 9999-9999", "111.222.33", "12345678-9 ");
		System.out.println("/n Pessoa fisica:");
		System.out.println("Nome:" + pessoaFisica.getNome());
		System.out.println("Telefone");
		System.out.println("cpf:" + pessoaFisica.getCpf());
		System.out.println("Rg: " + pessoaFisica.getRg());

		// Criando uma pessoa jurídica//
		PessoaJuridica pessoaJuridica = new PessoaJuridica("João da Silva", "(11) 9999-9999", "000000000-0");
		System.out.println("/n PessoaJurídica");
		System.out.println("Nome:" + pessoaJuridica.getNome());
		System.out.println("Telefone:" + pessoaJuridica.getTelefone());
		System.out.println("cnpj:" + pessoaJuridica.getCnpj());
		

	}

}
