public class Principal {
    public static void main(String[] args) {
        Jogo jogo = new Jogo("Medium");

        Jogavel p1 = new Jogavel("Paulo", 100, jogo, 3);

        NaoJogavel p2 = new NaoJogavel("Luisa", 100, jogo, false);

        jogo.adicionarPersonagem(p1);
        jogo.adicionarPersonagem(p2);

        System.out.println("TESTE 1");
        System.out.println("Jogador " + p1.getNome() + " vai atacar " + p2.getNome());
        System.out.println("Vitalidade inicial de " + p2.getNome() + ": " + p2.getVitalidade());

        // 2 golpes a
        p1.botaoA(p2);
        System.out.println("Apos primeiro golpe normal: " + p2.getVitalidade());
        p1.botaoA(p2);
        System.out.println("Apos segundo golpe normal: " + p2.getVitalidade());

        // 1 golpe b
        p1.botaoB(p2);
        System.out.println("Apos golpe especial: " + p2.getVitalidade());

        System.out.println("Vitalidade final de " + p2.getNome() + ": " + p2.getVitalidade());

        System.out.println("\nTESTE 2");
        System.out.println("Jogador " + p2.getNome() + " vai atacar " + p1.getNome());
        System.out.println("Vitalidade inicial de " + p1.getNome() + ": " + p1.getVitalidade());

        // golpe especial
        p2.aplicarGolpeEspecial(p1);
        System.out.println("Apos golpe especial: " + p1.getVitalidade());

        // golpe normal
        p2.aplicarGolpeNormal(p1);
        System.out.println("Apos golpe normal: " + p1.getVitalidade());

        System.out.println("Vitalidade final de " + p1.getNome() + ": " + p1.getVitalidade());
    }
}
