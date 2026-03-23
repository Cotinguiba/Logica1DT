import static java.lang.IO.*;

void main() {
    IO.print("Digite a media final: ");
    float MF = Float.parseFloat (readln());

    IO.print("digite a sua frequencia: ");
    float F = Float.parseFloat (readln());

    if(MF >= 7 && F >= 75){
        IO.print("Voce esta aprovado");
    }else if(MF < 5 && F < 75) {
        IO.print("Você esta de reprovado!");
    }else{
        IO.print("Voce esta de recuperação");
    }
}