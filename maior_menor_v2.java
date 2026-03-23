import static java.lang.IO.*;

void main() {
    IO.print("Qual a nota do 1° Bimestre ?: ");
    float B1 = Float.parseFloat(readln());

    IO.print("Qual a nota do 2° Bimestre ?: ");
    float B2 = Float.parseFloat(readln());

    IO.print("Qual a nota do 3° Bimestre ?: ");
    float B3 = Float.parseFloat(readln());

    IO.print("Qual a nota do 4° Bimestre ?: ");
    float B4 = Float.parseFloat(readln());

    //Processamento

    float mf = (B1+B2+B3+B4)/4;

    if(mf >= 5){
        IO.print("Aprovado e a sua media foi = " + mf);
    }else{
        IO.println("Reprovado e a sua media foi = " + mf);
    }
}