import java.util.Scanner;

public class Face {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int sintomas = 0;
        int resposta;

        while (sintomas != 5) {
            System.out.println("\nEscolha qual dessas doenças você gostaria de se examinar:");
            System.out.println("1 - ANSIEDADE");
            System.out.println("2 - DEPRESSÃO");
            System.out.println("3 - STRESS");
            System.out.println("4 - BURNOUT");
            System.out.println("5 - SAIR");
            System.out.print("Digite o número da opção: ");

            sintomas = scanner.nextInt();

            switch (sintomas) {
                // ==================== ANSIEDADE ====================
                case 1:
                    int ansiedade = 0;
                    System.out.println("\nVocê escolheu ANSIEDADE.");
                    System.out.println("Responda as perguntas com 1 para SIM e 0 para NÃO.");

                    System.out.print("Você tem tremores frequentes? ");
                    resposta = scanner.nextInt();
                    while (resposta != 1 && resposta != 0) {
                        System.out.print("Opção inválida! Digite 1 para SIM ou 0 para NÃO: ");
                        resposta = scanner.nextInt();
                    }
                    if (resposta == 1) ansiedade++;

                    System.out.print("Você sente palpitações? ");
                    resposta = scanner.nextInt();
                    while (resposta != 1 && resposta != 0) {
                        System.out.print("Opção inválida! Digite 1 para SIM ou 0 para NÃO: ");
                        resposta = scanner.nextInt();
                    }
                    if (resposta == 1) ansiedade++;

                    System.out.print("Você sente falta de ar? ");
                    resposta = scanner.nextInt();
                    while (resposta != 1 && resposta != 0) {
                        System.out.print("Opção inválida! Digite 1 para SIM ou 0 para NÃO: ");
                        resposta = scanner.nextInt();
                    }
                    if (resposta == 1) ansiedade++;

                    System.out.print("Você sente sudorese excessiva? ");
                    resposta = scanner.nextInt();
                    while (resposta != 1 && resposta != 0) {
                        System.out.print("Opção inválida! Digite 1 para SIM ou 0 para NÃO: ");
                        resposta = scanner.nextInt();
                    }
                    if (resposta == 1) ansiedade++;

                    System.out.print("Você sente a visão embaçando? ");
                    resposta = scanner.nextInt();
                    while (resposta != 1 && resposta != 0) {
                        System.out.print("Opção inválida! Digite 1 para SIM ou 0 para NÃO: ");
                        resposta = scanner.nextInt();
                    }
                    if (resposta == 1) ansiedade++;

                    if (ansiedade >= 3) {
                        System.out.println("\n Você tem sintomas de ANSIEDADE.");
                    } else {
                        System.out.println("\n Você não possui sintomas de ansiedade.");
                    }
                    break;

                // ==================== DEPRESSÃO ====================
                case 2:
                    int depressao = 0;
                    System.out.println("\nVocê escolheu DEPRESSÃO.");
                    System.out.println("Responda as perguntas com 1 para SIM e 0 para NÃO.");

                    System.out.print("Você sente tristeza constante? ");
                    resposta = scanner.nextInt();
                    while (resposta != 1 && resposta != 0) {
                        System.out.print("Opção inválida! Digite 1 ou 0: ");
                        resposta = scanner.nextInt();
                    }
                    if (resposta == 1) depressao++;

                    System.out.print("Você perdeu o interesse por atividades que gostava? ");
                    resposta = scanner.nextInt();
                    while (resposta != 1 && resposta != 0) {
                        System.out.print("Opção inválida! Digite 1 ou 0: ");
                        resposta = scanner.nextInt();
                    }
                    if (resposta == 1) depressao++;

                    System.out.print("Você sente cansaço ou falta de energia constante? ");
                    resposta = scanner.nextInt();
                    while (resposta != 1 && resposta != 0) {
                        System.out.print("Opção inválida! Digite 1 ou 0: ");
                        resposta = scanner.nextInt();
                    }
                    if (resposta == 1) depressao++;

                    System.out.print("Você tem dificuldade para dormir ou dorme demais? ");
                    resposta = scanner.nextInt();
                    while (resposta != 1 && resposta != 0) {
                        System.out.print("Opção inválida! Digite 1 ou 0: ");
                        resposta = scanner.nextInt();
                    }
                    if (resposta == 1) depressao++;

                    System.out.print("Você tem pensamentos negativos ou de inutilidade? ");
                    resposta = scanner.nextInt();
                    while (resposta != 1 && resposta != 0) {
                        System.out.print("Opção inválida! Digite 1 ou 0: ");
                        resposta = scanner.nextInt();
                    }
                    if (resposta == 1) depressao++;

                    if (depressao >= 3) {
                        System.out.println("\n Você tem sintomas de DEPRESSÃO.");
                    } else {
                        System.out.println("\n Você não possui sintomas de depressão.");
                    }
                    break;

                // ==================== STRESS ====================
                case 3:
                    int stress = 0;
                    System.out.println("\nVocê escolheu STRESS.");
                    System.out.println("Responda as perguntas com 1 para SIM e 0 para NÃO.");

                    System.out.print("Você se sente irritado com facilidade? ");
                    resposta = scanner.nextInt();
                    while (resposta != 1 && resposta != 0) {
                        System.out.print("Opção inválida! Digite 1 ou 0: ");
                        resposta = scanner.nextInt();
                    }
                    if (resposta == 1) stress++;

                    System.out.print("Você sente dores de cabeça frequentes? ");
                    resposta = scanner.nextInt();
                    while (resposta != 1 && resposta != 0) {
                        System.out.print("Opção inválida! Digite 1 ou 0: ");
                        resposta = scanner.nextInt();
                    }
                    if (resposta == 1) stress++;

                    System.out.print("Você sente tensão muscular constante? ");
                    resposta = scanner.nextInt();
                    while (resposta != 1 && resposta != 0) {
                        System.out.print("Opção inválida! Digite 1 ou 0: ");
                        resposta = scanner.nextInt();
                    }
                    if (resposta == 1) stress++;

                    System.out.print("Você sente dificuldades para dormir? ");
                    resposta = scanner.nextInt();
                    while (resposta != 1 && resposta != 0) {
                        System.out.print("Opção inválida! Digite 1 ou 0: ");
                        resposta = scanner.nextInt();
                    }
                    if (resposta == 1) stress++;

                    System.out.print("Você sente cansaço mental constante? ");
                    resposta = scanner.nextInt();
                    while (resposta != 1 && resposta != 0) {
                        System.out.print("Opção inválida! Digite 1 ou 0: ");
                        resposta = scanner.nextInt();
                    }
                    if (resposta == 1) stress++;

                    if (stress >= 3) {
                        System.out.println("\n Você tem sintomas de STRESS.");
                    } else {
                        System.out.println("\n Você não possui sintomas de stress.");
                    }
                    break;

                // ==================== BURNOUT ====================
                case 4:
                    int burnout = 0;
                    System.out.println("\nVocê escolheu BURNOUT.");
                    System.out.println("Responda as perguntas com 1 para SIM e 0 para NÃO.");

                    System.out.print("Você se sente esgotado emocionalmente? ");
                    resposta = scanner.nextInt();
                    while (resposta != 1 && resposta != 0) {
                        System.out.print("Opção inválida! Digite 1 ou 0: ");
                        resposta = scanner.nextInt();
                    }
                    if (resposta == 1) burnout++;

                    System.out.print("Você sente falta de motivação no trabalho? ");
                    resposta = scanner.nextInt();
                    while (resposta != 1 && resposta != 0) {
                        System.out.print("Opção inválida! Digite 1 ou 0: ");
                        resposta = scanner.nextInt();
                    }
                    if (resposta == 1) burnout++;

                    System.out.print("Você sente que não está rendendo bem nas suas tarefas? ");
                    resposta = scanner.nextInt();
                    while (resposta != 1 && resposta != 0) {
                        System.out.print("Opção inválida! Digite 1 ou 0: ");
                        resposta = scanner.nextInt();
                    }
                    if (resposta == 1) burnout++;

                    System.out.print("Você evita contato com colegas ou clientes? ");
                    resposta = scanner.nextInt();
                    while (resposta != 1 && resposta != 0) {
                        System.out.print("Opção inválida! Digite 1 ou 0: ");
                        resposta = scanner.nextInt();
                    }
                    if (resposta == 1) burnout++;

                    System.out.print("Você sente sintomas físicos como dor de cabeça ou insônia? ");
                    resposta = scanner.nextInt();
                    while (resposta != 1 && resposta != 0) {
                        System.out.print("Opção inválida! Digite 1 ou 0: ");
                        resposta = scanner.nextInt();
                    }
                    if (resposta == 1) burnout++;

                    if (burnout >= 3) {
                        System.out.println("\n Você tem sintomas de BURNOUT.");
                    } else {
                        System.out.println("\n Você não possui sintomas de burnout.");
                    }
                    break;

                // ==================== SAIR ====================
                case 5:
                    System.out.println("Saindo do programa...");
                    break;

                default:
                    System.out.println("Opção inválida. Tente novamente.\n");
            }
        }

        scanner.close();
    }
}
