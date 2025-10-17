package model.entities;


public abstract class Imovel {

	
    protected String endereco;
    protected String numero;
    protected boolean estaAlugado;

    	
    private double valorAluguel;
    private Proprietário proprietario;

    public Imovel(String endereco, String numero, double valorAluguel, Proprietário proprietario) {
        this.endereco = endereco;
        this.numero = numero;
        this.proprietario = proprietario;
        this.valorAluguel = valorAluguel;
        this.estaAlugado = false; 
    }

   

    public String getEndereco() {
        return endereco;
    }
    
    public String getNumero() {
        return numero;
    }

    public Proprietário getProprietário() {
        return proprietario;
    }

    public boolean estaAlugado() {
        return this.estaAlugado;
    }
    
    
    public String contatoProprietario() {
        return  this.proprietario.getTelefone();
    }
    
    
    public int calcularAluguel(int meses) {
        if (meses <= 0) {
            return 0;
        }
        return (int) (this.valorAluguel * meses);
    }
    
    
    public void alugar() {
        this.estaAlugado = true;
    }
    
    public void desocupar() {
    	this.estaAlugado = false;
    }
    
    public abstract String getStatus();
}