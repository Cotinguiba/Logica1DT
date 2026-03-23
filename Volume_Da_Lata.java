import java.lang.Math;
void main() {
    //entradas
    IO.print("Digite o valor do raio: ");
    float raio = Float.parseFloat(IO.readln());

    IO.print("Digite o valor da altura: ");
    float altura = Float.parseFloat(IO.readln());

    //Processamento
    double volume = Math.PI * Math.pow(raio, 2) * altura;

    //Saidas
    IO.print("Volume = " + String.format("%.2f", volume));
}