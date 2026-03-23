import static java.lang.IO.*;

void main() {
    IO.print("Tem quintal grande? (S/N) ");
    char quintal = readln().charAt(0);

    IO.print ("Pode pasear 2x ao dia? (S/N) ");
    char passear = readln().charAt(0);

    if (quintal == 'S' || passear =='S'){
        IO.print("Parabens você esta apto!");
    }else{
        IO.print("Infelizmente você não esta apto!");
    }
}