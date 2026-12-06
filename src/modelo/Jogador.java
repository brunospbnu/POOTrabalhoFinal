package modelo;

import java.io.Serializable;
import excecoes.NomeInvalidoException;
import excecoes.ValorMenorQue0Exception;


/**
 * Representa o jogador responsável por uma partida, armazenando seu nome,
 * pontuação acumulada, classe de personagem escolhida e resultado final.
 *
 * @author Bruno Schwabe Patrício, Davi Nathan Hames
 */

public class Jogador implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String nomeJogador;
	private int pontuacao;
	private String classePersonagem;
	private String resultado;
	
	/**
	 * Constrói um novo jogador com o nome e a pontuação inicial informados,
	 * definindo o resultado inicial como "Em andamento".
	 *
	 * @param nomeJogador nome do jogador (mínimo de 3 caracteres não vazios)
	 * @param pontuacao   pontuação inicial (não pode ser negativa)
	 * @throws NomeInvalidoException    se o nome for nulo, vazio ou menor que 3 caracteres
	 * @throws ValorMenorQue0Exception  se a pontuação for menor que zero
	 * @throws IllegalArgumentException se o resultado inicial for inválido
	 */
	
	public Jogador(String nomeJogador, int pontuacao) throws NomeInvalidoException, ValorMenorQue0Exception, IllegalArgumentException {
		setResultado("Em andamento");
		setNomeJogador(nomeJogador);
		setPontuacao(pontuacao);
	}

	
	// GETS e SETS ---------------------------------------
	
	public String getNomeJogador() {
		return nomeJogador;
	}

	public void setNomeJogador(String nomeJgador) throws NomeInvalidoException {
		if (nomeJgador == null || nomeJgador.length() < 3 || nomeJgador.isBlank()) {
			throw new NomeInvalidoException("O nome do Jogador");
		}
		this.nomeJogador = nomeJgador;
	}

	public int getPontuacao() {
		return pontuacao;
	}

	public void setPontuacao(int pontuacao) throws ValorMenorQue0Exception {
		if (pontuacao < 0) {
			throw new ValorMenorQue0Exception("A pontuação a ser definida");
		}
		this.pontuacao = pontuacao;
	}

	
	public String getClassePersonagem() {
		return classePersonagem;
	}

	public void setClassePersonagem(String classePersonagem) throws IllegalArgumentException {
		if (classePersonagem == null || classePersonagem.trim().isEmpty()) {
			throw new IllegalArgumentException("A classe do personagem não pode ser vazia.");
		}
		this.classePersonagem = classePersonagem;
	}

	public String getResultado() {
		return resultado;
	}

	public void setResultado(String resultado) {
		if (resultado == null || resultado.trim().isEmpty()) {
			throw new IllegalArgumentException("O resultado não pode ser vazio.");
		}
		this.resultado = resultado;
	}
	
	
	// METODO DE ADIÇÃO: ---------------------
	/**
	 * Soma uma quantidade de pontos à pontuação atual do jogador.
	 *
	 * @param pontos valor a ser adicionado (deve ser maior ou igual a zero)
	 * @throws ValorMenorQue0Exception se o valor informado for negativo
	 */
	public void addPontuacao(int pontos) throws ValorMenorQue0Exception {
		if (pontos < 0) {
			throw new ValorMenorQue0Exception("A pontuação a ser adicionada");
		}
		pontuacao += pontos;
	}

	

}
