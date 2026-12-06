package modelo;

import java.io.Serializable;
import excecoes.NomeInvalidoException;
import excecoes.ObjetoNuloException;
import excecoes.ValorMenorQue0Exception;
import excecoes.ValorMenorQue1Exception;

/**
 * Classe abstrata base para todas as entidades de combate do jogo
 * (heróis e inimigos), concentrando atributos vitais e ações comuns como
 * atacar, defender, receber dano e receber cura.
 *
 * @author Bruno Schwabe Patrício, Davi Nathan Hames
 */

public abstract class Entidade implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	private String nome;
	private int danoBase;
	private int vidaMaxima;
	private int vidaAtual;
	
	// Atributo que vai controlar o estado de defesa:
	private boolean estaDefendendo;
	
	
	/**
	 * Inicializa os atributos básicos de uma entidade de combate.
	 *
	 * @param nome           nome da entidade (mínimo de 3 caracteres)
	 * @param danoBase       valor base de ataque (mínimo 1)
	 * @param vidaMaxima     limite máximo de pontos de vida (mínimo 1)
	 * @param vidaAtual      pontos de vida atuais (mínimo 0)
	 * @param estaDefendendo indica se a entidade inicia em postura de defesa
	 * @throws NomeInvalidoException   se o nome for inválido
	 * @throws ValorMenorQue1Exception se danoBase ou vidaMaxima forem menores que 1
	 * @throws ValorMenorQue0Exception se vidaAtual for negativa
	 * @throws ObjetoNuloException     se algum parâmetro obrigatório for nulo
	 */
	
	public Entidade(String nome, int danoBase, int vidaMaxima, int vidaAtual, boolean estaDefendendo)
			throws NomeInvalidoException, ValorMenorQue1Exception, ValorMenorQue0Exception, ObjetoNuloException {
		setNome(nome);
		setDanoBase(danoBase);
		setVidaMaxima(vidaMaxima);
		setVidaAtual(vidaAtual);
		setEstaDefendendo(estaDefendendo);

	}

	// --------------------------------------

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) throws NomeInvalidoException {
		if (nome == null || nome.isBlank() || nome.length() < 3) {
			throw new NomeInvalidoException("Nome do(a) Entidade");
		}
		this.nome = nome;
	}

	public int getDanoBase() {
		return danoBase;
	}

	public void setDanoBase(int danoBase) throws ValorMenorQue1Exception {
		if (danoBase < 1) {
			throw new ValorMenorQue1Exception("Dano Base");
		}
		this.danoBase = danoBase;
	}

	public int getVidaMaxima() {
		return vidaMaxima;
	}

	public void setVidaMaxima(int vidaMaxima) throws ValorMenorQue1Exception {
		if (vidaMaxima < 1) {
			throw new ValorMenorQue1Exception("Vida Maxima");
		}
		this.vidaMaxima = vidaMaxima;
	}

	public int getVidaAtual() {
		return vidaAtual;
	}

	public void setVidaAtual(int vidaAtual) throws ValorMenorQue0Exception {
		if (vidaAtual < 0) {
			throw new ValorMenorQue0Exception("Vida Atual");
		}
		this.vidaAtual = vidaAtual;
	}

	public boolean estaDefendendo() {
		return estaDefendendo;
	}

	public void setEstaDefendendo(boolean estaDefendendo) {
		this.estaDefendendo = estaDefendendo;
	}

	// -----------------------------------------------
	
	
	
	/**
	 * Aplica dano à entidade. Se estiver defendendo e o dano for maior ou igual a 2,
	 * reduz o dano pela metade e encerra o estado de defesa. A vida nunca fica negativa.
	 *
	 * @param valor quantidade bruta de dano recebido (mínimo 1)
	 * @return mensagem descrevendo a defesa (se houver) e o dano efetivo sofrido
	 * @throws ValorMenorQue1Exception se o valor do dano for menor que 1
	 */
	
	// Metodo de receber dano considerando atributo de defesa
	public String receberDano(int valor) throws ValorMenorQue1Exception { 
		
		if (valor < 1) { // primeiro a validação do valor recebido.
			throw new ValorMenorQue1Exception("Dano Recebido");
		}
		
		// metodo alterado para String para retornar a informação da defesa efetuada e do dano recebido.
		String textoDeRetorno = "";
		
		
		// aplicação da defesa:
		if (this.estaDefendendo && valor >=2) { 
			// validação para que a defesa se aplique somente se for 2 ou mais o dano, 
			// para que ao dividir por 2 o resultado minimo seja 1 inteiro.
			
			valor = valor / 2; // ao defender, o dano do atacante será reduzido pela metade
			
			
			textoDeRetorno = this.nome + " defendeu metade do ataque! \n";

			// isso aqui vai resetar a defesa após absorver o golpe
			this.estaDefendendo = false;
		}

		
		this.vidaAtual -= valor;
		if (this.vidaAtual < 0) {
			this.vidaAtual = 0;
		}
		
		textoDeRetorno += this.nome + " recebeu " + valor + " de dano efetivo !!!\n ";
		
		return textoDeRetorno;

	}
	
	
	/**
	 * Recupera pontos de vida da entidade, respeitando o limite de {@code vidaMaxima}.
	 *
	 * @param valor quantidade de pontos de vida a restaurar (mínimo 1)
	 * @return mensagem informando a cura recebida
	 * @throws ValorMenorQue1Exception se o valor da cura for menor que 1
	 */
	
	public String receberCura(int valor) throws ValorMenorQue1Exception {
		if (valor < 1) {
			throw new ValorMenorQue1Exception("Cura Recebida");
		}
		
		if ((vidaAtual + valor) > vidaMaxima) {
			vidaAtual = vidaMaxima;
		}
		else {
			vidaAtual += valor;	
		}
		
		String textoDeRetorno = this.nome + " recebeu cura de " + valor + " unidades de vida !!! \n";
		return textoDeRetorno;
	}
	
	
	/**
	 * Executa um ataque básico contra outra entidade utilizando o {@code danoBase}.
	 *
	 * @param alvo entidade que receberá o ataque
	 * @return relato textual do ataque e do dano aplicado ao alvo
	 * @throws ObjetoNuloException     se o alvo for nulo
	 * @throws ValorMenorQue1Exception se o dano aplicado for inválido
	 */
	
	public String atacar(Entidade alvo) throws ObjetoNuloException, ValorMenorQue1Exception {
		if (alvo == null) {
			throw new ObjetoNuloException("Alvo");
		}
		String textoDeRetorno = this.nome + " efetuou uma tentativa de ataque de " + danoBase + " unidades de vida !!! \n";
		textoDeRetorno += alvo.receberDano(danoBase);
		return textoDeRetorno;
	}
	
	/**
	 * Ativa a postura de defesa da entidade para reduzir o próximo dano recebido.
	 *
	 * @return mensagem confirmando a ativação da defesa
	 */
	
	// Aqui o metodo de defesa muda o atribuo para true.
	public String defender() {
		this.estaDefendendo = true;
		return this.nome + " ativou a defesa !!!\n";
	}
	
	
	/**
	 * Retorna o caminho relativo do recurso de imagem associado à entidade.
	 *
	 * @return caminho da imagem no projeto
	 */
	public abstract String getCaminhoImagem();

}