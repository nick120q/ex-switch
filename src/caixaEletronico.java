void main() {
    Scanner sc = new Scanner(System.in);
    boolean sair = true;
    int choice;
    double op, money = 100;
    do {
        IO.println("\n\n\n\nHYPER MEGA CAIXA NICK'S");
        IO.println("1-CONSULTAR SALDO\n" +
                "2-SACAR DINHEIRO\n" +
                "3-DEPOSITAR DINHEIRO\n" +
                "4- SAIR");
        choice = sc.nextInt();
        switch (choice){
            case 1:
                IO.println("Seu saldo: R$"+money);
                break;
            case 2:
                IO.println("Quanto você quer sacar?");
                op = sc.nextDouble();
                money -= op;
                IO.println("Saldo atualizado com sucesso!");
                break;
            case 3:
                IO.println("Quanto você quer depositar?");
                op = sc.nextDouble();
                money += op;
                IO.println("Saldo atualizado com sucesso!");
                break;
            case 4:
                sair = false;
                break;
            default:
                IO.println("Escreva um número correto!");
        }
    }while(sair);
}