package Heranca;

public class PessoaFisica extends Pessoa {

	private String cpf;
	private String rg;

	public PessoaFisica(String nome, String telefone, String cpf, String rg) {
		super(nome, telefone);
		this.cpf = cpf;
		this.cpf = rg;

	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf() {
		this.cpf = cpf;
	}

	public String getRg() {
		return rg;
	}

	public void setRg() {
		this.rg = rg;

	}

}
