import static java.lang.IO.readln;

void main(){
    IO.print("Digite a sua altura: ");
    float altura = Float.parseFloat(readln());



    IO.print("Você tem algum problema cardíaco? Sim/Não: ");
    String problema = readln();

    if (altura > 1.50 && !problema.equals("Sim")) {
        IO.print("Você pode ir ao brinquedo");


    } else {
        IO.print("Você não pode ir ao brinquedo");




    }

}