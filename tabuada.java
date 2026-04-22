import static java.lang.IO.*;
void main() {
    IO.print("Digite o número da tabuada que você deseja: ");

    int num = Integer.parseInt(readln());
    for(int i = 1; i <= 10; i ++){
    IO.println(i + "X" + num + "=" + (i*num));
    }















}