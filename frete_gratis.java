import static java.lang.IO.readln;

void main() {
    IO.print("Digite o valor da compra: ");
    float valor =  Float.parseFloat(readln());

    if (valor >= 150){
        IO.println("Frete gratuito!");
    } else {
        IO.println("Frete a pagar!");
    }
}