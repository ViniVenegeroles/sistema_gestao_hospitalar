package Sistema_Gestao_Hospitalar;

public class ArvoreBinariaBusca {
    private NoArvore raiz;
    private int tamanho;

    public ArvoreBinariaBusca() {
        this.raiz = null;
        this.tamanho = 0;
    }

    public boolean inserir(Paciente paciente) {
        if (buscar(paciente.getProntuario()) != null) {
            return false;
        }
        raiz = inserirRecursivo(raiz, paciente);
        tamanho++;
        return true;
    }

    private NoArvore inserirRecursivo(NoArvore no, Paciente paciente) {
        if (no == null) {
            return new NoArvore(paciente);
        }
        if (paciente.getProntuario() < no.getPaciente().getProntuario()) {
            no.setEsquerda(inserirRecursivo(no.getEsquerda(), paciente));
        } else {
            no.setDireita(inserirRecursivo(no.getDireita(), paciente));
        }
        return no;
    }

    public Paciente buscar(int prontuario) {
        NoArvore atual = raiz;
        while (atual != null) {
            int chave = atual.getPaciente().getProntuario();
            if (prontuario == chave) {
                return atual.getPaciente();
            }
            if (prontuario < chave) {
                atual = atual.getEsquerda();
            } else {
                atual = atual.getDireita();
            }
        }
        return null;
    }

    public boolean remover(int prontuario) {
        if (buscar(prontuario) == null) {
            return false;
        }
        raiz = removerRecursivo(raiz, prontuario);
        tamanho--;
        return true;
    }

    private NoArvore removerRecursivo(NoArvore no, int prontuario) {
        if (no == null) {
            return null;
        }
        int chave = no.getPaciente().getProntuario();
        if (prontuario < chave) {
            no.setEsquerda(removerRecursivo(no.getEsquerda(), prontuario));
        } else if (prontuario > chave) {
            no.setDireita(removerRecursivo(no.getDireita(), prontuario));
        } else {
            if (no.getEsquerda() == null) {
                return no.getDireita();
            }
            if (no.getDireita() == null) {
                return no.getEsquerda();
            }
            NoArvore sucessor = menorNo(no.getDireita());
            no.setPaciente(sucessor.getPaciente());
            no.setDireita(removerRecursivo(no.getDireita(), sucessor.getPaciente().getProntuario()));
        }
        return no;
    }

    private NoArvore menorNo(NoArvore no) {
        while (no.getEsquerda() != null) {
            no = no.getEsquerda();
        }
        return no;
    }

    public void percursos() {
        if (raiz == null) {
            System.out.println("Nenhum paciente cadastrado.");
            return;
        }
        System.out.println("In-ordem ");
        emOrdem(raiz);
        System.out.println(" Pré-ordem ");
        preOrdem(raiz);
        System.out.println(" Pós-ordem ");
        posOrdem(raiz);
    }

    private void emOrdem(NoArvore no) {
        if (no != null) {
            emOrdem(no.getEsquerda());
            System.out.println(no.getPaciente());
            emOrdem(no.getDireita());
        }
    }

    private void preOrdem(NoArvore no) {
        if (no != null) {
            System.out.println(no.getPaciente());
            preOrdem(no.getEsquerda());
            preOrdem(no.getDireita());
        }
    }

    private void posOrdem(NoArvore no) {
        if (no != null) {
            posOrdem(no.getEsquerda());
            posOrdem(no.getDireita());
            System.out.println(no.getPaciente());
        }
    }

    public boolean estaVazia() {
        return raiz == null;
    }

    public int getTamanho() {
        return tamanho;
    }
}
