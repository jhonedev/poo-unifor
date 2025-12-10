public class Aluno extends Pessoa{

    //Atributos
    private int matricula;
    
    // Construtor da subclasse Aluno
    public Aluno(String nome, int idade, String cpf, int matricula) {
        // Chamando o construtor da classe pai (Pessoa) com o (super)
        super(nome, idade, cpf);
        this.matricula = matricula;
    }

    public void pagarMensalidade(){
        
    }

    // Métodos get e set
    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }
}
