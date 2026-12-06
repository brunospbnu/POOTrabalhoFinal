package modelo;

import excecoes.ObjetoNuloException;
import excecoes.RecursoInsuficienteException;
import excecoes.ValorMenorQue0Exception;
import excecoes.ValorMenorQue1Exception;


/**
 * Classe abstrata que representa os heróis controláveis pelo jogador.
 * Estende {@link Entidade} adicionando gerenciamento de recurso especial,
 * custo de habilidade e inventário de poções.
 *
 * @author Bruno Schwabe Patrício, Davi Nathan Hames
 */


public abstract class Personagem extends Entidade{

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private int recursoAtual;
	private int recursoMaximo;
	private int custoRecursoHabilidade;
	private Inventario inventario;
	
	
	/**
	 * Constrói um personagem jogável com seus atributos de combate, recurso e inventário.
	 *
	 * @param nome                   nome da classe do personagem
	 * @param danoBase               dano base de ataque
	 * @param vidaMaxima             vida máxima
	 * @param vidaAtual              vida atual
	 * @param recursoAtual           quantidade atual do recurso especial
	 * @param recursoMaximo          capacidade máxima do recurso especial
	 * @param estaDefendendo         estado inicial de defesa
	 * @param inventario             inventário de poções do personagem
	 * @param custoRecursoHabilidade custo de recurso para usar a habilidade especial
	 * @throws ValorMenorQue0Exception se vidaAtual ou recursoAtual forem negativos
	 * @throws ValorMenorQue1Exception se valores máximos, dano ou custo forem menores que 1
	 * @throws ObjetoNuloException     se o inventário for nulo
	 */

	public Personagem(String nome, int danoBase, int vidaMaxima, int vidaAtual, int recursoAtual, int recursoMaximo,
			boolean estaDefendendo, Inventario inventario, int custoRecursoHabilidade) throws ValorMenorQue0Exception, ValorMenorQue1Exception, ObjetoNuloException {

		super(nome, danoBase, vidaMaxima, vidaAtual, estaDefendendo);
		setRecursoAtual(recursoAtual);
		setRecursoMaximo(recursoMaximo);
		setCustoRecursoHabilidade(custoRecursoHabilidade);
		setInventario(inventario);
	}

	// ----------------------------------------

	public int getRecursoAtual() {
		return recursoAtual;
	}

	public void setRecursoAtual(int recursoAtual) throws ValorMenorQue0Exception {
		if (recursoAtual < 0) {
			throw new ValorMenorQue0Exception("Recurso Atual");
		}
		this.recursoAtual = recursoAtual;
	}

	public int getRecursoMaximo() {
		return recursoMaximo;
	}

	public void setRecursoMaximo(int recursoMaximo) throws ValorMenorQue1Exception {
		if (recursoMaximo < 1) {
			throw new ValorMenorQue1Exception("Recurso Maximo");
		}
		this.recursoMaximo = recursoMaximo;
	}

	public Inventario getInventario() {
		return inventario;
	}

	public void setInventario(Inventario inventario) throws ObjetoNuloException {
		if (inventario == null) {
			throw new ObjetoNuloException("O inventário");
		}
		this.inventario = inventario;
	}
	
	public int getCustoRecursoHabilidade() {
		return custoRecursoHabilidade;
	}

	public void setCustoRecursoHabilidade(int custoRecursoHabilidade) throws ValorMenorQue1Exception {
		if (custoRecursoHabilidade < 1 ) {
			throw new ValorMenorQue1Exception("O custo da habilidade");
		}
		this.custoRecursoHabilidade = custoRecursoHabilidade;
	}
	
	
	// --------------------------------------
	
	/**
	 * Consulta a quantidade de poções disponíveis no inventário do personagem.
	 *
	 * @return número atual de poções
	 */
	
	public int abrirInventario() {
		return this.inventario.getQtdPocoes();
	}
	
	
	/**
	 * Tenta consumir uma poção do inventário para curar 20 pontos de vida.
	 *
	 * @return mensagem indicando se a poção foi consumida ou se o estoque estava vazio
	 */
	
	public String tomarPocao() {
		boolean pocaoConsumida = this.inventario.consumirPocao();
		if (pocaoConsumida) {
			this.receberCura(20);
			return this.getNome() + " tomou uma poção !!!";
		}
		else {
			return this.getNome() + " não conseguiu tomar a poção !!!";
		}
		
	}
	
	/**
	 * Executa a habilidade especial específica da subclasse contra o inimigo alvo,
	 * consumindo o recurso correspondente.
	 *
	 * @param alvo inimigo que sofrerá o efeito da habilidade
	 * @return relato textual da habilidade executada
	 * @throws RecursoInsuficienteException se o personagem não possuir recurso suficiente
	 */
	public abstract String usarHabilidade(Inimigo alvo) throws RecursoInsuficienteException;
	
	
	public abstract String getCaminhoImagem();
	
	
	/**
	 * Retorna o nome do recurso utilizado pela classe (ex.: Força, Mana, Foco).
	 *
	 * @return nome do recurso da subclasse
	 */
	public abstract String getNomeRecurso();
	
	/**
	 * Retorna uma breve descrição do efeito da habilidade especial da classe
	 * para exibição na interface gráfica.
	 *
	 * @return descrição resumida da habilidade
	 */
	public abstract String getDescricaoHabilidade();

}
