void main() {
    Scanner sc = new Scanner(System.in);
    String meses;
    IO.println("Digita o numero de um mes ai (max 12)");
    meses = sc.next();
    switch (meses){
        case "1":
            meses = "janeiro";
            break;
        case "2":
            meses = "fevereiro";
            break;
        case "3":
            meses = "março";
            break;
        case "4":
            meses = "abril";
            break;
        case "5":
            meses = "maio";
            break;
        case "6":
            meses = "junho";
            break;
        case "7":
            meses = "julho";
            break;
        case "8":
            meses = "agosto";
            break;
        case "9":
            meses = "setembro";
            break;
        case "10":
            meses = "outubro";
            break;
        case "11":
            meses = "novembro";
            break;
        case "12":
            meses = "dezembro";
            break;
        default:
            meses = "nao existe mes com esse numero";
    }
    IO.println(meses);
}