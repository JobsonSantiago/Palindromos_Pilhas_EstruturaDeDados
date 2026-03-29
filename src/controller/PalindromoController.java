package controller;
import model.*;

public class PalindromoController {

	public PalindromoController() {
		super();
	}
	
	Pilha p = new Pilha();
	
	public String invertePalavra(String palavra) {
		//Inicializando variavel que armazenará palavraInvertida
		String palavraInvertida = "";
		//Enquanto i<tamanho da palavra:
		for(int i = 0; i<palavra.length(); i++) {
			//Utilizando substring é retirada individualmente cada uma das letras das palavras
			//as letras são salvas em uma pilha
			String letra = palavra.substring(i, i+1);
			p.push(letra);
		}
		//Enquanto a pilha não estiver vazia, as letras são retiradas da pilha, 
		//formando uma palavra invertida em relação a original
		while(!p.isEmpty()) {
			try {
				palavraInvertida = palavraInvertida + p.pop();
			} catch (Exception e) {
				System.err.println(e.getMessage());
			}
		}
		//Retornando a palavra invertida
		return palavraInvertida;

	}
	//Método que compara as palavras e retorna se é palindromo ou não
	public boolean comparaPalavras(String palavra, String palavraInvertida) {
		if(palavra.equals(palavraInvertida)) {
			return true;
		}
		else {
			return false;
		}
	}

}
