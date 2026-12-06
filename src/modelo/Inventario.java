package modelo;

import java.io.Serializable;
import excecoes.ValorMenorQue0Exception;

/**
 * Gerencia o estoque de poções de cura pertencente a um {@link Personagem}.
 *
 * @author Bruno Schwabe Patrício, Davi Nathan Hames
 */


public class Inventario implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private int qtdPocoes;
	
	
	/**
	 * Cria um inventário com a quantidade inicial de poções especificada.
	 *
	 * @param qtdPocoes quantidade inicial de poções (mínimo 0)
	 * @throws ValorMenorQue0Exception se a quantidade for negativa
	 */
	public Inventario(int qtdPocoes) throws ValorMenorQue0Exception {
		setQtdPocoes(qtdPocoes);
	}

	public int getQtdPocoes() {
		return qtdPocoes;
	}

	public void setQtdPocoes(int qtdPocoes) throws ValorMenorQue0Exception {
		if (qtdPocoes <0) {
			throw new ValorMenorQue0Exception("A quantidade de poções");
		}
		this.qtdPocoes = qtdPocoes;
	}
	
	/**
	 * Adiciona uma poção ao inventário.
	 */
	public void addPocao() {
		qtdPocoes += 1;
	}
	
	
	/**
	 * Consome uma poção do inventário, caso haja estoque disponível.
	 *
	 * @return {@code true} se uma poção foi consumida; {@code false} se o estoque estiver vazio
	 */
	public boolean consumirPocao() {
		boolean pocaoConsumida = false;
		
		if (qtdPocoes > 0) {
			qtdPocoes -= 1;
			pocaoConsumida = true;
		}
		
		return pocaoConsumida;
	}
	
	
}
