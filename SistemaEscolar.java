public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[8];

        System.out.println("Digite as 8 notas anuais do aluno:");

        // Receber as 8 notas
        for (int i = 0; i < 8; i++) {
            System.out.print((i + 1) + "º Bimestre: ");
            notas[i] = scanner.nextDouble();
        }

        // Calcular médias bimestrais (já são as notas digitadas)
        double media1b = notas[0];
        double media2b = notas[1];
        double media3b = notas[2];
        double media4b = notas[3];
        double media5b = notas[4];
        double media6b = notas[5];
        double media7b = notas[6];
        double media8b = notas[7];

        // Calcular médias semestrais (4 bimestres cada semestre)
        double media1sem = (notas[0] + notas[1] + notas[2] + notas[3]) / 4.0;
        double media2sem = (notas[4] + notas[5] + notas[6] + notas[7]) / 4.0;

        // Média final (média das médias semestrais)
        double mediaFinal = (media1sem + media2sem) / 2.0;

        // Exibir resultados
        System.out.println("\nPráticas");
        System.out.printf("1º Bimestre: %.1f\n", media1b);
        System.out.printf("2º Bimestre: %.1f\n", media2b);
        System.out.printf("3º Bimestre: %.1f\n", media3b);
        System.out.printf("4º Bimestre: %.1f\n", media4b);
        System.out.printf("1º Semestre: %.1f\n", media1sem);
        System.out.println("----------------------");
        System.out.printf("5º Bimestre: %.1f\n", media5b);
        System.out.printf("6º Bimestre: %.1f\n", media6b);
        System.out.printf("7º Bimestre: %.1f\n", media7b);
        System.out.printf("8º Bimestre: %.1f\n", media8b);
        System.out.printf("2º Semestre: %.1f\n", media2sem);
        System.out.println("----------------------");
        System.out.printf("Média Final: %.1f\n", mediaFinal);

        scanner.close();
    }
}