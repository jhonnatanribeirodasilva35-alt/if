void main() {
    Scanner leitor = new Scanner(System.in);
    int idade = 20;
    System.out.println("-----------------------------------------------------------");
    System.out.println("Verificação para a retirada da carteira de motorista");
    System.out.println("-----------------------------------------------------------");
    System.out.println("Quantos anos você tem? ");
    idade = leitor.nextInt();
    if (idade >= 18) {
        System.out.println("Parabéns você já é de maior e já tem idade para tirar a carteira de motorista");
    } else {
        System.out.println("Você ainda não possui mais de 18 anos para tirar a carteira de motorista");
    }

    System.out.println("você saber ler e escrever e possui o cpf com o comprovante de residência em mãos? (true/false)");
    boolean verificar = leitor.nextBoolean();
    if (verificar) {
        System.out.println("Você passou nos requisitos básicos, boa sorte na prova teórica e na aula pratica");
    } else {
        System.out.println("Você não passou nos requisitos básico");
    }

    leitor.close();
}
