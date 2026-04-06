public class ListaAluno {
    Aluno[] arrayDeAlunos;
    public int tamanho;
    public ListaAluno() {
        this.arrayDeAlunos = new Aluno[60];
        this.tamanho = 0;
    }
    
    public void inserirOrdenada(Aluno aluno){
        if(tamanho >= arrayDeAlunos.length){
            System.out.println("lista cheia");
            return;
        }

        int pos = 0;
        while(pos < tamanho && arrayDeAlunos[pos].getRGM() < aluno.getRGM()){
            pos++;
        }
    
        for(int i = tamanho; i> pos; i--){
            arrayDeAlunos[i] =  arrayDeAlunos[i-1];
        }

        arrayDeAlunos[pos] = aluno;
        tamanho++;
    }

    public void exibir(){

        if(tamanho == 0){
            System.out.println("Lista vazia");
            return;
        }

        for(int i =0; i < this.tamanho; i++){
            Aluno alunoAtual = arrayDeAlunos[i];
            System.out.println("Aluno RGM: " + alunoAtual.getRGM());
            System.out.println("Disciplinas:");
            alunoAtual.getListaDisciplinaEncadeada().exibir();
            System.out.println();
        }
    }

    public Aluno buscaSequencial(int rgm){
        for (int i=0; i< tamanho; i++){
            if(rgm == arrayDeAlunos[i].getRGM())
                return arrayDeAlunos[i];
        }
        
        return null;
    }

    public Aluno buscaBinaria(int rgm){
        int inicio = 0;
        int fim = tamanho - 1;

        while(inicio <= fim){
            int meio = (inicio + fim) / 2;
            int rgmMeio = arrayDeAlunos[meio].getRGM();

            if(rgmMeio == rgm){ 
                return arrayDeAlunos[meio];
            }else if (rgm < rgmMeio){ //se o rgm passado como input for menor que o do meio
                fim = meio - 1; //entao remove tudo que vem após o meio
                
            }else{
                inicio = meio + 1; // caso contrario remove tudo que vem antes do meio
            }
        }
        return null;
    }

    public boolean remover(int rgm){
        int pos = -1;
        for (int i = 0; i< this.tamanho; i++){
            if(arrayDeAlunos[i].getRGM() == rgm){
                pos = i;
                break;
            }
        }

        if(pos == -1){
            return false;
        }

        for (int i= pos; i < tamanho - 1; i++ ){
            arrayDeAlunos[i] = arrayDeAlunos[i+1];
        }

        arrayDeAlunos[tamanho-1] = null;
        tamanho--;
        return true;
    }

}
