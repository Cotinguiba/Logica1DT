import static java.lang.IO.*;

void main() {
    //Entradas
    IO.print("Qual o tempo gasto na viagem ?: ");
    float T = Float.parseFloat(readln());
    IO.print("Qual a velocidade media ?: ");
    float V = Float.parseFloat(readln());

    //Processamentos
    float D = T * V;
    float LU = D / 12;

    //Saidas
    IO.println("A velocidade média utilizada na viagem foi: "+ V + " km/h");
    IO.println("O tempo gasto na viagem foi: "+ T + " hora(s)");
    IO.println("A distância percorrida na viagem foi: "+ D + " km");
    IO.println("A quantidade de combustivel utilizado na viagem foi: "+ String.format("%.0f", LU) + " litros");
}