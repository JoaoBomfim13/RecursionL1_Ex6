package view;

import javax.swing.*;
import controller.NoSumController;

public class Principal {

	public static void main (String[] args) {
		
		NoSumController noSumController = new NoSumController();
		
		int n1 = Integer.parseInt(JOptionPane.showInputDialog("Insira um número natural"));
		int n2 = Integer.parseInt(JOptionPane.showInputDialog("Insira um número natural"));
		
		if (n1 < 0) {
			n1 = Integer.parseInt(JOptionPane.showInputDialog("Insira um número NATURAL ( > 0)"));
		}
		if (n2 < 0) {
			n2 = Integer.parseInt(JOptionPane.showInputDialog("Insira um número NATURAL ( > 0)"));
		}
		
		int res = noSumController.noSum(n1, n2);
		
		System.out.print(res);
	}
}
