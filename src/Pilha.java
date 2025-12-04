public class Pilha {
    int tamanho;
    int topo;
    Object vetor[];

    Pilha(int tam){
        topo = -1;
        this.tamanho = tam;
        vetor = new Object[this.tamanho];
    }

    public boolean isVazia(){
        return topo == -1;
    }

    public boolean cheia(){
        return topo == tamanho - 1;
    }

    public void empilhar(Object elem){
        if(!cheia()){
            topo++;
            vetor[topo] = elem;
        } else {
            System.out.println("Pilha cheia");
        }
    }

    public Object desempilhar(){
        if(isVazia()){
            System.out.println("Pilha vazia");
            return null;
        } else {
            Object valorDesempilhado = vetor[topo];
            vetor[topo] = null;
            topo--;
            return valorDesempilhado;
        }
    }

    public void exibePilha(){
        if(isVazia())
            System.out.println("Pilha vazia");
        else{
            for(int i = topo; i >= 0; i--){
                System.out.println("Elemento: " + vetor[i] + " posição: " + i);
            }
        }
    }

    // 👉 helper pra usar no Swing
    public String exibeComoString() {
        if (isVazia()) {
            return "Pilha vazia";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = topo; i >= 0; i--) {
            sb.append("Topo[").append(i).append("] = ")
                    .append(vetor[i])
                    .append("\n");
        }
        return sb.toString();
    }
}
