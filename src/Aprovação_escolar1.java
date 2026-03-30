import static java.lang.IO.readln;

void main() {
    IO.println("Digite a nota: ");
    float nota = Float.parseFloat(readln());

    if (nota >= 7){
        IO.println("Você está aprovado!");
    }else {
        IO.println("Você está reprovado!");
    }
}