import static java.lang.IO.*;

void main() {
    //Entradas
    IO.print("Qual o tempo gasto na viagem ?: ");
    float T = Float.parseFloat(readln());

    IO.print("Qual a velocidade media ?: ");
    float V = Float.parseFloat(readln());

    IO.print("Entre com a autonomia: ");
    float A = Float.parseFloat(readln());

    IO.print("Qual o valor do combustivel ?: ");
    float C = Float.parseFloat(readln());
    //Processamentos
    float D = T * V;
    float LU = D / A;
    float VCG = C * LU;

    //Saidas
    IO.println("A velocidade média utilizada na viagem foi: "+ V + " km/h");
    IO.println("O tempo gasto na viagem foi: "+ T + " hora(s)");
    IO.println("A distância percorrida na viagem foi: "+ D + " km");
    IO.println("A autonomia do veiculo é: " + A + " Km/L");
    IO.println("A quantidade de combustivel utilizado na viagem foi: "+ String.format("%.0f", LU) + " litros");
    IO.println("O valor total gasto de gasolina foi: R$ "+ String.format("%.0f", VCG));
}