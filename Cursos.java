public class Cursos {
    String nomeCurso;
    int cargaHoraria;
    double mensalidade;

    static int totalCursosCriados=0;

    public Cursos(){
        totalCursosCriados++;
    }
    public void setCargaHoraria(int cargaHoraria ) {
        this.cargaHoraria=cargaHoraria;
    }
    public void setNomeCurso(String nomeCurso) {
        this.nomeCurso = nomeCurso;
    }
    public void setMensalidade(double mensalidade) {
        this.mensalidade = mensalidade;
    }
    public void setTotalCursosCriados(int totalCursosCriados) {
        this.totalCursosCriados = totalCursosCriados;
    }
    public int getTotalCursosCriados() {
        return totalCursosCriados;
    }
    public int getCargaHoraria() {
        return cargaHoraria;
    }
    public double getMensalidade() {
        return mensalidade;
    }
    public String getNomeCurso() {
        return nomeCurso;
    }
    public void MostrarDadosCurso(){
        System.out.println("\n");
        System.out.println("Nome do curso:"+nomeCurso);
        System.out.println("Carga horaria: "+cargaHoraria);
        System.out.println("Mensalidade: "+mensalidade);
    }

}

