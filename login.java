import static java.lang.IO.*;

void main() {
    IO.print("Login: ");
    String login = (readln());

    IO.print("Senha: ");
    String senha = (readln());

    if (login.equals("admin") && senha.equals("1234")){
        IO.print("Login bem sucedido!");
    }else {
        IO.print("Você nao tem permissão de acesso !");
    }
}