public class Main {
    public static void main(String[] args) {

        //Criando os objetos diciplinas
        Disciplina logica = new Disciplina(01, 2, "Lógica");
        Disciplina matematica = new Disciplina(02, 1, "Matemática");
        Disciplina poo = new Disciplina(03, 2,"Programação orientada a objetos");

        //Criando os objetos alunos regulares e bolsistas do tipo Aluno que é a classe Pai
        Aluno pedroRegular = new Regular("Pedro", 15, "222.735.330-98", 132);
        Aluno marcosRegular = new Regular("Marcos", 16, "153.669.110-01", 145);
        Aluno julioBolsista = new Bolsista("Julio", 14, "373.318.320-77", 178);

        //Criando o objeto professor
        Professor alanProfessor = new Professor("Alan", 28, "526.835.960-65", "Engenharia de software");

        //Criando os visitantes
        Visitante saraVisitante = new Visitante("Sara", 16, "681.793.220-33");
        Visitante henriqueVisitante = new Visitante("Henrique", 19, "559.020.510-70");

        //Criando os objetos turma com os professores e disciplinas => Aqui as turmas já são criadas com a diciplina, professor e o código da turma
        Turma turmaA = new Turma(logica, alanProfessor, 23);
        Turma turmaB = new Turma(matematica, alanProfessor, 22);
        Turma turmaC = new Turma(poo, alanProfessor, 21);

        //Adicionando alunos as turmas A
        turmaA.adicionarAluno(pedroRegular);
        turmaA.adicionarAluno(marcosRegular);
        turmaA.adicionarAluno(julioBolsista);

        //Adicionando alunos as turmas B
        turmaB.adicionarAluno(pedroRegular);
        turmaB.adicionarAluno(marcosRegular);
        turmaB.adicionarAluno(julioBolsista);

        //Adicionando alunos as turmas C
        turmaC.adicionarAluno(pedroRegular);
        turmaC.adicionarAluno(marcosRegular);
        turmaC.adicionarAluno(julioBolsista);

        //Imprimindo as informações das turmas, código, professor, disciplina e a lista dos alunos matriculados
        System.out.println("Código da turma: " + turmaA.getCodigo());
        System.out.println("Professor: " + turmaA.getProfessor().getNome());
        System.out.println("Disciplina: " + turmaA.getDisciplina().getNome());
        System.out.println("Lista dos alunos matriculados na turma " + turmaA.getCodigo() + ": ");
        turmaA.listarAlunos();

        System.out.println("===============================================");
        System.out.println("Código da turma: " + turmaB.getCodigo());
        System.out.println("Professor: " + turmaB.getProfessor().getNome());
        System.out.println("Disciplina: " + turmaB.getDisciplina().getNome());
        System.out.println("Lista dos alunos matriculados na turma " + turmaB.getCodigo() + ": ");
        turmaB.listarAlunos();

        System.out.println("===============================================");
        System.out.println("Código da turma: " + turmaC.getCodigo());
        System.out.println("Professor: " + turmaC.getProfessor().getNome());
        System.out.println("Disciplina: " + turmaC.getDisciplina().getNome());
        System.out.println("Lista dos alunos matriculados na turma " + turmaC.getCodigo() + ": ");
        turmaC.listarAlunos();
    }
}
