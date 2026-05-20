void main() {
    Scanner sc = new Scanner(System.in);
    String verificar;
    boolean vogal = false;
    IO.println("DIGITA UMA LETRA AI, VOU VER SE É VOGAL");
    verificar = sc.next();
    switch (verificar){
        case "A":
            vogal = true;
            break;
        case "E":
            vogal = true;
            break;
        case "I":
            vogal = true;
            break;
        case "O":
            vogal = true;
            break;
        case "U":
            vogal = true;
            break;
    }
    if (vogal){
        IO.println("É VOGAL");
    }else{
        IO.println("NAO É VOGAL");
    }
}