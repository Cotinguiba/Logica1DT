import static java.lang.IO.*;

void main() {

    IO.print("Qual sua idade ? ");
    int idade = Integer.parseInt(readln());

    if( idade >= 18){
        IO.println("Voce e maior de idade !");
    }else {
        IO.println ("Voce e menor de idade !");
    }
}