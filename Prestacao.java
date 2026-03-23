import static java.lang.IO.*;

void main() {
    //Entrada
    IO.print("Qual o valor da divida ?: ");
    float V = Float.parseFloat(readln());
    IO.print("Qual o valor da taxa ?: ");
    float TA = Float.parseFloat(readln());
    IO.print("Qual o tempo a ser pago ?: ");
    float TE = Float.parseFloat(readln());

    //Processamento
    float P = V + (V*(TA/100)*TE);

    //Saida
    IO.println("O valor total da sua prestação e de: R$ " + String.format("%.2f", P));
}