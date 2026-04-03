public class NoDisciplina {
    private Disciplina disciplina;
    private NoDisciplina proximoNo;
    
    public NoDisciplina(Disciplina disciplina) {
        this.disciplina = disciplina;
        this.proximoNo = null;
    }

    public Disciplina getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(Disciplina disciplina) {
        this.disciplina = disciplina;
    }

    public NoDisciplina getProximoNo() {
        return proximoNo;
    }

    public void setProximoNo(NoDisciplina proximoNo) {
        this.proximoNo = proximoNo;
    }
    
}
