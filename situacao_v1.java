import static java.lang.IO.*;

void main() {
    IO.print(" Digite a nota: ");
    float nota = Float.parseFloat(readln());

    if (nota >= 7){
        IO.print("Aprovado !");
    }else{
        IO.print("Reprovado !");
    }
}