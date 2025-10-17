package model.entities;

public class Casa extends Imovel {


	public Casa(String endereco, String numero, double valorAluguel, Proprietário proprietario) {
      
        super(endereco, numero, valorAluguel, proprietario);
    }

    @Override
    public String getStatus() {
       
        if (this.estaAlugado()) {
            return "A casa está alugada.";
        } else {
            return "A casa está disponível.";
        }
    }
}
	
	
	

