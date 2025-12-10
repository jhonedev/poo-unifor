public abstract class Pessoa {

    //Atributos
    private String nome;
    private int idade;
    private String cpf;

    //Construtor da superclasse Pessoa
    public Pessoa(String nome, int idade, String cpf) {
        this.nome = nome;
        this.idade = idade;
        this.cpf = cpf;
    }
    public void fazerAniversario(){
        //Quando chamar essa funcao, a pessoa acrescentará mais 1 ano.
        this.idade = this.idade + 1;
    }

    // Abaixo contém os métodos para definir e obter os atributos get e set
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
}
