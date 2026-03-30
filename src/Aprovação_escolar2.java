import static java.lang.IO.readln;

void main() {
    IO.println("Digite sua média final: ");
    float mf = Float.parseFloat(readln());

    IO.println("Digite sua presença: ");
    float presenca = Float.parseFloat(readln());

    if(mf >= 7 && presenca >= 75){
        IO.println("Você está aprovado!");
    }else if(mf < 5 && presenca < 75){

        IO.println("Você está reprovado");
    }else{
        IO.println("Você está de recuperação!");

    }
}