void main() {
    //Entradas
    IO.print("Digite o valor de grus Fahrenheit: ");
    //String fString = IO.readln();
    float f = Float.parseFloat(IO.readln());
    //Processamento
    float c = ((f-32)*5)/9;
    //Saidas
    IO.print("A temperatura em graus Celsius = " +c);
}