import static java.lang.IO.*;

void main() {

    //Entrada
    IO.print("Entrar com o valor: ");
    float valor = Float.parseFloat(readln());

    IO.print("Entre com a taxa:");
    float taxa = Float.parseFloat(readln());

    IO.print("Entre com o tempo:");
    float tempo = Float.parseFloat(readln());

    //Processamento
    float prestacao = valor + (valor + (taxa / 100) + tempo);

    //Saída
    IO.println("Prestacao = " + String.format("%.2f", prestacao));
}