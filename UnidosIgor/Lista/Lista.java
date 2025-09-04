package Lista;

public class Lista {
    private Celula primeira;
    private Celula ultima;
    private int totalDeElementos = 0;

    public void adicionaNoComeco(Object elemento) {
        Celula nova = new Celula(elemento);
        if (this.totalDeElementos == 0) {
            this.primeira = this.ultima = nova;
        } else {
            nova.setProxima(this.primeira);
            this.primeira.setAnterior(nova);
            this.primeira = nova;
        }
        this.totalDeElementos++;
    }

    public void adicionaNoFim(Object elemento) {
        if (this.totalDeElementos == 0) {
            adicionaNoComeco(elemento);
        } else {
            Celula nova = new Celula(elemento);
            nova.setAnterior(this.ultima);
            this.ultima.setProxima(nova);
            this.ultima = nova;
            this.totalDeElementos++;
        }
    }

    public void adiciona(int posicao, Object elemento) {
        if (posicao == 0) {
            adicionaNoComeco(elemento);
        } else if (posicao == this.totalDeElementos) {
            adicionaNoFim(elemento);
        } else {
            Celula anterior = pegaCelula(posicao - 1);
            Celula proxima = anterior.getProxima();
            Celula nova = new Celula(elemento);

            nova.setProxima(proxima);
            nova.setAnterior(anterior);
            anterior.setProxima(nova);
            proxima.setAnterior(nova);

            this.totalDeElementos++;
        }
    }

    public void listar() {
        Celula atual = this.primeira;
        while (atual != null) {
            System.out.print(atual.getElemento());
            if (atual.getProxima() != null) {
                System.out.print(" - ");
            }
            atual = atual.getProxima();
        }
        System.out.println();
    }

    private boolean posicaoOcupada(int posicao) {
        return posicao >= 0 && posicao < this.totalDeElementos;
    }

    private Celula pegaCelula(int posicao) {
        if (!posicaoOcupada(posicao)) {
            throw new IllegalArgumentException("Posição não existe");
        }
        Celula atual = primeira;
        for (int i = 0; i < posicao; i++) {
            atual = atual.getProxima();
        }
        return atual;
    }

    public void removeDoComeco() {
        if (!posicaoOcupada(0)) {
            throw new IllegalArgumentException("Posição não existe");
        }
        this.primeira = this.primeira.getProxima();
        if (this.primeira != null) {
            this.primeira.setAnterior(null);
        } else {
            this.ultima = null;
        }
        this.totalDeElementos--;
    }

    public void removeDoFim() {
        if (!posicaoOcupada(this.totalDeElementos - 1)) {
            throw new IllegalArgumentException("Posição não existe");
        }
        if (this.totalDeElementos == 1) {
            removeDoComeco();
        } else {
            this.ultima = this.ultima.getAnterior();
            this.ultima.setProxima(null);
            this.totalDeElementos--;
        }
    }

    public void remove(int posicao) {
        if (!posicaoOcupada(posicao)) {
            throw new IllegalArgumentException("Posição não existe");
        }
        if (posicao == 0) {
            removeDoComeco();
        } else if (posicao == this.totalDeElementos - 1) {
            removeDoFim();
        } else {
            Celula atual = pegaCelula(posicao);
            Celula anterior = atual.getAnterior();
            Celula proxima = atual.getProxima();

            anterior.setProxima(proxima);
            proxima.setAnterior(anterior);

            this.totalDeElementos--;
        }
    }
}
