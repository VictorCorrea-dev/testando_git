import static java.lang.IO.readln;
void main() {
    IO.println("Você possui um quintal grande? (Sim/Não):");
    char quintal = readln().charAt(0);

    IO.println("Você se compromete a passear com o pet duas vezes ao dia? (Sim/Não):");
    char passear = readln().charAt(0);

    if(quintal == 'S' || passear == 'S') {
        IO.println("Você pode adotar!");
    }else {
        IO.println("Você não pode adotar!");
    }







}