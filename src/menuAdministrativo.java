void main() {
    Scanner sc = new Scanner(System.in);
    int choice;
    boolean sair = true;
    IO.println("TUFF NICK'S BURGUER GAMES");
    do{
        IO.println("1-CADASTRAR USUÁRIO\n" +
                "2-LISTAR USUÁRIOS\n" +
                "3-ATUALIZAR USUÁRIO\n" +
                "4-EXCLUIR USUÁRIOS\n" +
                "5-ENCERRAR SISTEMA");
        choice = sc.nextInt();
        switch (choice){
            case 1:
                IO.println("CADASTRAR USUARIO");
                break;
            case 2:
                IO.println("LISTAR USUÁRIOS");
                break;
            case 3:
                IO.println("ATUALIZAR USUÁRIOS");
                break;
            case 4:
                IO.println("EXCLUIR USUÁRIOS");
                break;
            case 5:
                IO.println("ENCERRAR SISTEMA");
                sair = false;
                break;
        }
    }while(sair);
}