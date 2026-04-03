public class ListaDisciplina {
    NoDisciplina inicio;
    int tamanho;

    public ListaDisciplina(){
        this.inicio = null;
        this.tamanho = 0;
    }

    public void inserirNaLista(Disciplina disciplina){
        NoDisciplina novoNo = new NoDisciplina(disciplina);
        if(inicio == null){
            inicio = novoNo;
        }else{
            NoDisciplina atual = inicio;
            while  (atual.getProximoNo() != null){
                atual = atual.getProximoNo();
            }

            atual.setProximoNo(novoNo); //após atingir o ultimo nó, seta 
        }
        tamanho++;

    }

    public boolean remover(String nomeDaDisciplina){
        if (inicio == null ) return false; //caso a lista esteja vazia, ou seja, nao aponta para nenhum nó

        if (inicio.getDisciplina().getNome().equals(nomeDaDisciplina)){
            inicio = inicio.getProximoNo();
            tamanho--;
            return true;
        }

        NoDisciplina atual = inicio;
        while(atual.getProximoNo() != null){
            if(atual.getProximoNo().getDisciplina().getNome().equals(nomeDaDisciplina)){
                atual.setProximoNo(atual.getProximoNo().getProximoNo()); // o proximo nó, passa a ser o próximo do proximo
                 // logo, o nó que o atual ESTAVA apontando, deixa de ser referenciado
                tamanho--;
                return true;
            }
            atual = atual.getProximoNo();
        }
        return false;

    }

    public void exibir() {
        NoDisciplina atual = inicio;
        while (atual != null) {
            System.out.println("  - " + atual.getDisciplina().getNome());
            atual = atual.getProximoNo();
        }
    }
}
