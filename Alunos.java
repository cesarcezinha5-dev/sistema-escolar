public class Alunos {
    String raAluno;
    String nomeAluno;
    String emailAluno;
    Cursos curso;
    int totalAlunosMatriculados;

    static int totalAlunos = 0;

    public Alunos(){
        totalAlunosMatriculados++;
    }
    public void setRaAluno(String raAluno ) {
        this.raAluno = raAluno;
    }
    public void setNomeAluno(String nomeAluno) {
        this.nomeAluno = nomeAluno;
    }
    public void setEmailAluno(String emailAluno) {
        this.emailAluno = emailAluno;
    }
    public void setTotalAlunosMatriculados(int totalAlunosMatriculados) {
        this.totalAlunosMatriculados = totalAlunosMatriculados;
    }
    public void setCursos(Cursos cursos) {
        this.curso = cursos;
    }
    public String getRaAluno() {
        return raAluno;
    }
    public String getNomeAluno() {
        return nomeAluno;
    }
    public String getEmailAluno() {
        return emailAluno;
    }
    public int getTotalAlunos() {
        return totalAlunos;
    }
    public Cursos getCursos() {
        return curso;
    }
    public void MostrardadosAluno(){
        System.out.println("Nome do aluno: "+nomeAluno);
        System.out.println("RA aluno: "+ raAluno);
        System.out.println("Email: "+emailAluno);
        System.out.println("Curso matriculado: "+curso.getNomeCurso());
        System.out.println("\n");
    }


}

