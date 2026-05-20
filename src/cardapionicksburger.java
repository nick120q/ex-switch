void main() {
    Scanner sc = new Scanner(System.in);
    int escolha, preco;
    String produto;
    IO.println("ULTIMATE NICK'S BURGER TUFF DO CACHORRO CHAMADO NICK BROOOOOOOOOOOOOOOOOOOOOOOOOOOO");
    IO.println("---------------------CARDAPIO TUFF---------------------");
    IO.println("1- X-BURGER NICKS-BURG\n" +
            "2- X-SALADA NICKS-SALAD\n" +
            "3- REFRIGERANTE NICKS-COLA\n" +
            "4- BATATA FRITA NICKS-FRIES\n" +
            "5- SALE CACHORRO NICKS NO PRECINHO!!!!!!!!!!");
    escolha = sc.nextInt();
    switch (escolha){
        case 1:
            produto = "NICKS-BURG";
            preco = 15;
            break;
        case 2:
            produto = "NICKS-SALAD";
            preco = 18;
            break;
        case 3:
            produto = "NICKS-COLA";
            preco = 7;
            break;
        case 4:
            produto = "NICKS-FRIES";
            preco = 12;
            break;
        case 5:
            produto = "CACHORRO-NICKS";
            preco = 6767;
            break;
        default:
            produto = "PRODUTO NAO ENCONTRADO";
            preco = 0;
            break;
    }
    IO.println("PRODUTO: " + produto + "\n" +
            "VALOR: R$" + preco);
}