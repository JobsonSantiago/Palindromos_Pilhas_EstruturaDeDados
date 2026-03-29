package view;
import javax.swing.JOptionPane;

import controller.*;
import model.*;

public class Principal {

	public static void main(String[] args) {
		PalindromoController c = new PalindromoController();
		
		String palavra = JOptionPane.showInputDialog("Digite a palavra: ");

		if(c.comparaPalavras(palavra, c.invertePalavra(palavra))) {
			System.out.println("Palindromo");
		}else {
			System.out.println("Não palindromo");
		}

	}

}
