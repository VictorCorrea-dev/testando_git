import static java.lang.IO.*;

void main() {
    //Entradas
    IO.print("Entre com o valor do tempo:");
    float tempo = Float.parseFloat(readln());

    IO.print("Entre com o valor da velocidade:");
    float velocidade = Float.parseFloat(readln());

    IO.println("Entre com a autonomia:");
    float autonomia = Float.parseFloat(readln());

    IO.print("Entre com o valor do combustivel: ");
    float preco = Float.parseFloat(readln());

    //Processamento
    float distancia = tempo * velocidade;
    float litros = distancia/autonomia;
    float custo = litros * preco;


    //Saída
    IO.println("Tempo:" + tempo + "(hora(s)");
    IO.println("Velocidade:" + velocidade + "km/h");
    IO.println("Distancia = " + distancia + "Km");
    IO.println("litros de combustível: " + String.format("%.1f%n", litros) + "litros");
    IO.println("Autonomia = " + autonomia + "KM/l");
    IO.println("Custo da viagem:" + String.format("%.2f", custo));
}
