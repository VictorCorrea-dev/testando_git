import static java.lang.IO.readln;
void main() {
    IO.println("Digite o valor da compra: ");
    float valor = Float.parseFloat(readln());

    if(valor >= 150) {
        IO.println("Frete grátis!");
    }else {
        IO.println("Frete pago!");
    }
}