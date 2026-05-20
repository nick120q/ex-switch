void main() {
    Scanner sc = new Scanner(System.in);
    String choice;
    IO.println("VAMOS VER O NIVEL DE ACESSO DA SUA PESSOA");
    IO.println("O QUE VOCÊ É??????");
    IO.println("C- CLIENTE\n" +
            "F- FUNCIONARIO\n" +
            "A- ADM");
    choice = sc.next();
    switch (choice){
        case "C":
            IO.println("NENHUM RECURSO DE ADM");
            break;
        case "F":
            IO.println("POUCOS RECURSOS DE ADM");
            break;
        case "A":
            IO.println("FULL ADM PRO MAX");
            break;
        default:
            IO.println("DIGITA CERTO POR FAVORRRRRRRRRRRRRRRRRRRRRRRRRR");
            break;
    }
}