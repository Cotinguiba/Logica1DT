import static java.lang.IO.readln;

void main() {
    IO.print("Digite a sua altura: ");
    float altura = Float.parseFloat(readln());

    IO.print("Você tem algum problema cardiaco? Sim/Não ");

    String problema = readln();

    if (altura > 1.50 && !problema.equals("Sim")){
        IO.println("Pode ir no brinquedo !");
    } else {
        IO.println("Não vai no brinquedo !");
    }
}