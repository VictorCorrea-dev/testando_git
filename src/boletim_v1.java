import static java.lang.IO.*;

void main() {

    //Entrada
    IO.print("Digite a nota do primeiro bimestre:");
    float n1 = Float.parseFloat(readln());

    IO.print("Digite a nota do segundo bimestre:");
    float n2 = Float.parseFloat(readln());

    IO.print("Digite a nota do terceiro bimestre:");
    float n3 = Float.parseFloat(readln());

    IO.print("Digite a nota do quarto bimestre:");
    float n4 = Float.parseFloat(readln());


    //Processamento
    float mf = ((n1 + n2 + n3 + n4) / 4);

    //Saída
    if(mf >= 7){
        IO.print("Aprovado e sua media final =" + mf);

    } else {
        IO.print("Reprovado e sua media final =" + mf);
    }