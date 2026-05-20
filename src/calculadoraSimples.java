void main() {
    Scanner sc = new Scanner(System.in);
    int n1, n2, resultado;
    String operation;
    IO.println("OMEGA CALCULADORA TUFF(nick's burger corporation)\n\n");
    IO.println("DIGITE O NUMERO TUFF AI");
    n1 = sc.nextInt();
    IO.println("DIGITA O SEGUNDO AI");
    n2 = sc.nextInt();
    IO.println("QUAL OPERACAO TU VAI USAR?");
    IO.println("+\n" +
            "-\n" +
            "*\n" +
            "/");
    operation = sc.next();
    switch (operation){
        case "+":
            resultado = n1 + n2;
            break;
        case "-":
            resultado = n1 - n2;
            break;
        case "*":
            resultado = n1 * n2;
            break;
        case "/":
            resultado = n1 / n2;
            break;
        default:
            IO.println("DIGITA CERTO MANO");
            operation = sc.next();
            return;
    }
    IO.println("RESULTADO = "+ resultado);
}