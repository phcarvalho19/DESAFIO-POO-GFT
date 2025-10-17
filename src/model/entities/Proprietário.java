package model.entities;

public class Proprietário {

	private String nome;
	private String telefone;
	private String cpf;
	
	
	
	public Proprietário() {
	}

	public Proprietário(String nome, String telefone, String cpf) {
        this.nome = nome;
        this.telefone = telefone;
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getCpf() {
        return cpf;
    }
}
	

