public class Professor extends Pessoa {

    //Atributos
    private String centro;
    
    // Construtor da subclasse Professor
    public Professor(String nome, int idade, String cpf, String centro) {
        // Chamando o construtor da classe pai (Pessoa) com o (super)
        super(nome, idade, cpf);
        this.centro = centro;
    }

    public void darAula(){
        
    }

    //Métodos get e set
    public String getCentro() {
        return centro;
    }

    public void setCentro(String centro) {
        this.centro = centro;
    }
}
