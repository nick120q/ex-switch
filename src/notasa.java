void main() {
    Scanner sc = new Scanner(System.in);
    String choice;
    IO.println("COMO VOCÊ É COMO ALUNO????");
    IO.println("A- EXCELENTE\n" +
            "B- BOM\n" +
            "C- REGULAR\n" +
            "D- RUIM");
    choice = sc.next();
    switch (choice) {
        case "A":
            IO.println("VOCÊ É OTIMO PARABEEEEENS!!!!!!!!!!!!!!!!!!!!!!!");
            break;
        case "B":
            IO.println("VOCÊ É GOOD CONGRATULATIONS!!!!!!!!!!!!!!!");
            break;
        case "C":
            IO.println("VOCÊ ESTÁ NA MÉDIA, VAMOS MELHORAR!!!!!!!!");
            break;
        case "D":
            IO.println("VAMOS MELHORAR, PORQUE TA PÉSSIMO");
        default:
            IO.println("DIGITA CERTO POR FAVORRRRRRRRRRRRRRRRRRRRRRRRRR");
            break;
    }
}