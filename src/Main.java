void main() {
    int dia = 2;

    switch (dia){
        case 1:
            IO.println("hoje é domingo");
            break;
        case 2:
            IO.println("hoje é segunda");
            break;
        case 3:
            IO.println("hoje é terça");
            break;
        case 4:
            IO.println("hoje é quarta");
            break;
        case 5:
            IO.println("hoje é quinta");
            break;
        case 6:
            IO.println("hoje é sexta");
            break;
        case 7:
            IO.println("hoje é sábado");
            break;
        default:
            IO.println("Digite um dia existente");
    }
}