package model.entities;

public class Apartamento extends Imovel {

	private int numeroApartamento;

	 public Apartamento(String endereco, String numero, int numeroApartamento, double valorAluguel, Proprietário proprietario) {
	        super(endereco, numero, valorAluguel, proprietario);
	        this.numeroApartamento = numeroApartamento;
    }

    @Override
    public String getStatus() {
        String status = this.estaAlugado() ? "alugado" : "disponível";
        return "O apartamento de número " + this.numeroApartamento + " está " + status + ".";
    }
}
	

