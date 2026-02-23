package controller;

public class NoSumController {

	public NoSumController (){}
	
	public int noSum(int n1, int n2) {
		
//		Quando n2 chega a 0 é porque n1 já foi incrementado n2 vezes.
		if (n2 == 0) {
			return n1; 
		}
//		Incrementa n1 e decrementa n2 . Fazendo o n1 + 1 n2 vezes.
		else {
			return noSum(++n1, --n2);
		}
	}
}
