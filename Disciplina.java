public class Disciplina {
    
    //Atributos
    private int codigo;
    private int semestre;
    private String nome;

    //Construtor da classe Disciplina
    public Disciplina(int codigo, int semestre, String nome) {
        this.codigo = codigo;
        this.semestre = semestre;
        this.nome = nome;
    }

    //Métodos get e set
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public int getSemestre() {
        return semestre;
    }
    
    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }

    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
}
