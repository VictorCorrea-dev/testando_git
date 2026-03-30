import static java.lang.IO.*;

void main() {
    //Entrada
    IO.print("Digite a sua idade: ");
    int idade = Integer.parseInt(readln());

    //Processamento
    if (idade >= 18) {
        IO.print("Você é maior de idade");

    } else {
        IO.print("Você é menor de idade ");

    }


}