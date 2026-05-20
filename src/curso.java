void main() {
    Scanner sc = new Scanner(System.in);
    int choice;
    IO.println("OPCOES DE CURSOS:\n" +
            "1- JAVA\n" +
            "2- BANCO DE DADOS\n" +
            "3- DESENVOLVIMENTO WEB\n" +
            "4- REDES\n");
    choice = sc.nextInt();
    switch (choice){
        case 1:
            IO.println("CURSO DE JAVA TUFF COM VARIAS PROGRAMAÇÕES TUFFS");
            break;
        case 2:
            IO.println("CURSO DE BANCO DE DADOS COM VARIOS DADOS E BASTANTE DADOS PARA ANALISE TUFF");
            break;
        case 3:
            IO.println("CURSO DE DESENVOLVIMENTO WEB COM VARIAS PROGRAMAÇÕES TUFFS MAS AGR NA WEB MT TUFF");
            break;
        case 4:
            IO.println("CURSO DE REDES COM VARIAS REDES E CONEXÕES DE INTERNET E REDE TUFF");
    }
}