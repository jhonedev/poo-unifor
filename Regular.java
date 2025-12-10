public class Regular extends Aluno {

    // Construtor da subclasse Regular
    public Regular(String nome, int idade, String cpf, int matricula) {
        // Chamando o construtor da classe pai (Aluno) com o (super)
        super(nome, idade, cpf, matricula);
    }

    // Sobreposição do método pagarMensalidade
    @Override
    public void pagarMensalidade(){
        System.out.println("Pagando mensalidade.");
    }
}
