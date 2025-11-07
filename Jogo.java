import java.util.ArrayList;

public class Jogo {
    private String dificuldade;
    private ArrayList<Personagem> listaPersonagens;

    public Jogo(String dificuldade) {
        this.dificuldade = dificuldade;
        this.listaPersonagens = new ArrayList<Personagem>();
    }

    public String getDificuldade() {
        return dificuldade;
    }

    public void setDificuldade(String dificuldade) {
        this.dificuldade = dificuldade;
    }

    public ArrayList<Personagem> getListaPersonagens() {
        return listaPersonagens;
    }

    public void adicionarPersonagem(Personagem personagem) {
        listaPersonagens.add(personagem);
    }

    public void removerPersonagem(Personagem personagem) {
        listaPersonagens.remove(personagem);
    }
}
