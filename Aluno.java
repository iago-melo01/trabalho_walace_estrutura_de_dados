public class Aluno {

    private int RGM;
    private ListaDisciplina listaDisciplinaEncadeada;

    public int getRGM() {
        return RGM;
    }
    public void setRGM(int rGM) {
        RGM = rGM;
    }
    public Aluno(int rGM) {
        RGM = rGM;
        this.listaDisciplinaEncadeada = new ListaDisciplina();
    }
    
    public void inserirNaListaDisciplina(Disciplina disciplina){
        this.listaDisciplinaEncadeada.inserirNaLista(disciplina);
    }

    public ListaDisciplina getListaDisciplinaEncadeada() {
        return listaDisciplinaEncadeada;
    }
    
}
