import java.io.*;
import java.util.*;

public class PorscheTycoon {

    static class Carro implements Serializable {
        private static final long serialVersionUID = 1L;
        private static int contadorId = 1;

        int id;
        String modelo;
        int ano; // 🔥 novo campo
        double precoBase;
        double precoAtual;
        int cavalos;
        String upgrade;
        int demanda;

        public Carro(String modelo, int ano, double precoBase, int cavalos) {
            this.id = contadorId++;
            this.modelo = modelo;
            this.ano = ano;
            this.precoBase = precoBase;
            this.precoAtual = precoBase;
            this.cavalos = cavalos;
            this.upgrade = "Original";
            this.demanda = 5;
        }

        public void atualizarPreco() {
            double fatorDemanda = 1 + (demanda - 5) * 0.05;
            precoAtual = precoBase * fatorDemanda;

            if (!upgrade.equals("Original")) {
                precoAtual *= 1.10;
            }
        }

        public void aplicarUpgrade() {
            cavalos += 80;
            precoBase += 50000;
            upgrade = "Stage";
        }

        public void exibir() {
            System.out.println("\nID: " + id + " | " + modelo);
            System.out.println("Ano: " + ano); // 🔥 aparece agora
            System.out.printf("Preço: R$ %.2f\n", precoAtual);
            System.out.println("Potência: " + cavalos + "cv");
            System.out.println("Upgrade: " + upgrade);
            System.out.println("Demanda: " + demanda);
        }
    }

    static Random random = new Random();

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<Carro> estoque = new ArrayList<>();
        ArrayList<Carro> garagem = new ArrayList<>();

        double saldo = 1000000;
        double saldoIA = 1000000;

        // 🔥 Porsche com anos reais
        estoque.add(new Carro("911 Carrera", 2024, 900000, 385));
        estoque.add(new Carro("911 Turbo S", 2024, 1500000, 650));
        estoque.add(new Carro("718 Cayman", 2024, 600000, 300));
        estoque.add(new Carro("Taycan", 2024, 800000, 408));
        estoque.add(new Carro("Cayenne", 2024, 750000, 340));
        estoque.add(new Carro("Panamera", 2024, 850000, 353));
        estoque.add(new Carro("918 Spyder", 2015, 7000000, 887));
        estoque.add(new Carro("Carrera GT", 2006, 10000000, 612));

        int opcao;

        do {

            // Atualização econômica
            for (Carro c : estoque) {
                c.demanda += random.nextInt(3) - 1;
                if (c.demanda < 1) c.demanda = 1;
                if (c.demanda > 10) c.demanda = 10;
                c.atualizarPreco();
            }

            // IA compra
            if (!estoque.isEmpty()) {
                Carro escolhaIA = estoque.get(random.nextInt(estoque.size()));
                if (saldoIA >= escolhaIA.precoAtual && random.nextBoolean()) {
                    saldoIA -= escolhaIA.precoAtual;
                    estoque.remove(escolhaIA);
                    System.out.println("IA comprou: " + escolhaIA.modelo);
                }
            }

            System.out.println("\n=== PORSCHE TYCOON ===");
            System.out.printf("Seu saldo: R$ %.2f\n", saldo);
            System.out.printf("Saldo IA: R$ %.2f\n", saldoIA);

            System.out.println("1 - Ver estoque");
            System.out.println("2 - Comprar carro");
            System.out.println("3 - Minha garagem");
            System.out.println("4 - Correr");
            System.out.println("5 - Ranking");
            System.out.println("6 - Sair");

            opcao = scanner.nextInt();

            switch (opcao) {

                case 1:
                    for (Carro c : estoque) c.exibir();
                    break;

                case 2:
                    System.out.print("ID para comprar: ");
                    int idCompra = scanner.nextInt();
                    for (Carro c : estoque) {
                        if (c.id == idCompra && saldo >= c.precoAtual) {
                            saldo -= c.precoAtual;
                            garagem.add(c);
                            estoque.remove(c);
                            System.out.println("Você comprou!");
                            break;
                        }
                    }
                    break;

                case 3:
                    for (Carro c : garagem) c.exibir();
                    break;

                case 4:
                    if (garagem.isEmpty()) {
                        System.out.println("Você não tem carro!");
                        break;
                    }
                    Carro seuCarro = garagem.get(random.nextInt(garagem.size()));
                    int adversario = 300 + random.nextInt(500);

                    System.out.println("Seu carro: " + seuCarro.modelo + " (" + seuCarro.cavalos + "cv)");
                    System.out.println("Adversário: " + adversario + "cv");

                    if (seuCarro.cavalos > adversario) {
                        double premio = 100000 + random.nextInt(200000);
                        saldo += premio;
                        System.out.println("Você venceu! Ganhou R$ " + premio);
                    } else {
                        System.out.println("Você perdeu!");
                    }
                    break;

                case 5:
                    double patrimonio = saldo;
                    for (Carro c : garagem) patrimonio += c.precoAtual;

                    System.out.printf("Seu patrimônio: R$ %.2f\n", patrimonio);
                    System.out.printf("IA patrimônio: R$ %.2f\n", saldoIA);

                    if (patrimonio > saldoIA)
                        System.out.println("Você está ganhando da IA!");
                    else
                        System.out.println("IA está na frente!");
                    break;

                case 6:
                    System.out.println("Encerrando jogo...");
                    break;
            }

        } while (opcao != 6);

        scanner.close();
    }
}
