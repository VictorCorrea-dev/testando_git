import static java.lang.IO.readln;
void main() {
    IO.println("Digite o valor da compra: ");
    float valor = Float.parseFloat(readln());

    IO.print("Você é cliente premium? Sim/Não");
    char cliente = readln().charAt(0);

    if (valor >= 150 || cliente == 'S') {
        IO.println("Frete grátis!");
    } else {
        IO.println("Frete pago!");
    }
}