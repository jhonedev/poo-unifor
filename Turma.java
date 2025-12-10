import java.util.ArrayList;
import java.util.List;   // TODO: Modificado nao  tinha o import

public class Turma {

    //Atributos
    private int codigo;
    private Disciplina disciplina;
    private Professor professor;
    private List<Aluno> alunos;   // TODO: Modificado antes era private ArrayList<Aluno> alunos;

    //Contrutor da classe Turma
    public Turma(Disciplina disciplina, Professor professor, int codigo) {
        this.disciplina = disciplina;
        this.professor = professor;
        this.codigo = codigo;
        this.alunos = new ArrayList<>();
    }

    //Métodos para adicinar, remover e listar alunos
    public void adicionarAluno(Aluno aluno){
        alunos.add(aluno);
    }

    public void removerAluno(Aluno aluno){
        alunos.remove(aluno);
    }

    public void listarAlunos(){
        for (Aluno aluno : alunos) {
            System.out.println(aluno.getNome());
        }
    }

    //Métodos get e set
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public Disciplina getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(Disciplina disciplina) {
        this.disciplina = disciplina;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public List<Aluno> getAlunos() {
        return alunos;
    }

    public void setAlunos(List<Aluno> alunos) {
        this.alunos = alunos;
    }

}
