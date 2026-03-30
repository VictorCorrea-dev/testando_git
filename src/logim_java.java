import static java.lang.IO.readln;
void main() {
    IO.println("Digite o usuario:");
    String usuario = readln();

    IO.println("Digite sua senha: ");
    String senha = readln();

    if(usuario.equals("admin") && senha.equals("1234")){
        IO.print("Login bem sucedido!");
    }else {
        IO.print("Você não tem permissão de acesso!");
    }
