//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Cursos curso1 = new Cursos();
        Cursos curso2 = new Cursos();
        Cursos curso3 = new Cursos();
        Cursos curso4 = new Cursos();
        Cursos curso5 = new Cursos();

        curso1.setNomeCurso("Informatica");
        curso1.setCargaHoraria(120);
        curso1.setMensalidade(250.0);

        curso2.setNomeCurso("Administração");
        curso2.setCargaHoraria(120);
        curso2.setMensalidade(250.0);

        curso3.setNomeCurso("Logistica");
        curso3.setCargaHoraria(120);
        curso3.setMensalidade(250.0);

        curso4.setNomeCurso("Enfermagem");
        curso4.setCargaHoraria(120);
        curso4.setMensalidade(250.0);

        curso5.setNomeCurso("Inglês");
        curso5.setCargaHoraria(120);
        curso5.setMensalidade(250.0);

        Alunos aluno1 = new Alunos();
        Alunos aluno2 = new Alunos();
        Alunos aluno3 = new Alunos();
        Alunos aluno4 = new Alunos();
        Alunos aluno5 = new Alunos();
        Alunos aluno6 = new Alunos();

        aluno1.setNomeAluno("João");
        aluno1.setRaAluno("2092034");
        aluno1.setEmailAluno("Joaojo4o@gmail.com");
        aluno1.setCursos(curso1);
        System.out.println();

        aluno2.setNomeAluno("Maria");
        aluno2.setRaAluno("2077629");
        aluno2.setEmailAluno("Mariasilva3@gmail.com");
        aluno2.setCursos(curso1);
        System.out.println();

        aluno3.setNomeAluno("Marcia");
        aluno3.setRaAluno("2562356");
        aluno3.setEmailAluno("MarciadeDeus@gmail.com");
        aluno3.setCursos(curso4);
        System.out.println();

        aluno4.setNomeAluno("Pedro");
        aluno4.setRaAluno("2093865");
        aluno4.setEmailAluno("Pedrin777@gmail.com");
        aluno4.setCursos(curso3);
        System.out.println();

        aluno5.setNomeAluno("Amanda");
        aluno5.setRaAluno("2065234");
        aluno5.setEmailAluno("AmandaAlmeida82@hotmail");
        aluno5.setCursos(curso2);
        System.out.println();

        aluno6.setNomeAluno("Tayna");
        aluno6.setRaAluno("2870096");
        aluno6.setEmailAluno("Tayna2208@gmail.com");
        aluno6.setCursos(curso5);
        System.out.println("\n");

        curso1.MostrarDadosCurso();
        curso2.MostrarDadosCurso();
        curso3.MostrarDadosCurso();
        curso4.MostrarDadosCurso();
        curso5.MostrarDadosCurso();

        aluno1.MostrardadosAluno();
        aluno2.MostrardadosAluno();
        aluno3.MostrardadosAluno();
        aluno4.MostrardadosAluno();
        aluno5.MostrardadosAluno();
        aluno6.MostrardadosAluno();

        System.out.println("Total de cursos: " + Cursos.totalCursosCriados);
        System.out.println("Total de alunos matriculados: " + Alunos.totalAlunos);
        
    }








}