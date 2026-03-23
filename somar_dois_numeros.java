void main (){
	// Entrada(s)
	IO.print("Digite a temperatura em graus Celcius: ");
	String c = IO.readln();

	//Processamento(s)
	float graus_c = Float.parseFloat(c);
	float f = graus_c * 9 / 5 + 32;

	//Saida(s)
	IO.print(f);

}