public class NaoJogavel extends Personagem {
    private boolean aliado;

    public NaoJogavel(String nome, int vitalidade, Jogo jogo, boolean aliado) {
        super(nome, vitalidade, jogo);
        this.aliado = aliado;
    }

    public boolean getAliado() {
        return aliado;
    }

    public void setAliado(boolean aliado) {
        this.aliado = aliado;
    }

    @Override
    public void aplicarGolpeEspecial(Personagem adversario) {
        int dano = 0;
        String dificuldade = getJogo().getDificuldade();

        if (dificuldade.equals("Easy")) {
            dano = 20;
        } else if (dificuldade.equals("Medium")) {
            dano = 30;
        } else if (dificuldade.equals("Hard")) {
            dano = 40;
        }

        int novaVitalidade = adversario.getVitalidade() - dano;
        adversario.setVitalidade(novaVitalidade);
    }
}
