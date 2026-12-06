package modelo;

import excecoes.RecursoInsuficienteException;

/**
 * Representa a classe jogável Arqueiro, equilibrando ataque e defesa por meio
 * do recurso Foco e da habilidade Flecha Divina.
 *
 * @author Bruno Schwabe Patrício, Davi Nathan Hames
 */

public class Arqueiro extends Personagem {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Constrói um personagem da classe Arqueiro com os atributos especificados.
	 *
	 * @param nome                   nome da classe do personagem
	 * @param danoBase               dano base de ataque
	 * @param vidaMaxima             vida máxima
	 * @param vidaAtual              vida atual
	 * @param recursoAtual           quantidade atual de Foco
	 * @param recursoMaximo          capacidade máxima de Foco
	 * @param estaDefendendo         indica se inicia em postura de defesa
	 * @param mochila                inventário de poções do personagem
	 * @param custoRecursoHabilidade custo de Foco para usar a habilidade especial
	 */
	
	public Arqueiro(String nome, int danoBase, int vidaMaxima, int vidaAtual, int recursoAtual, int recursoMaximo,
			boolean estaDefendendo, Inventario mochila,  int custoRecursoHabilidade) throws RecursoInsuficienteException {
		super(nome, danoBase, vidaMaxima, vidaAtual, recursoAtual, recursoMaximo, estaDefendendo, mochila, custoRecursoHabilidade);
	}

	/**
	 * Executa a habilidade Flecha Divina, causando {@code danoBase + 10} ao inimigo,
	 * ativando a postura de defesa e consumindo o custo de Foco configurado.
	 *
	 * @param alvo inimigo que receberá o disparo
	 * @return relato textual da habilidade, do dano causado e da defesa ativada
	 * @throws RecursoInsuficienteException se não houver Foco suficiente
	 */
	
	@Override
	public String usarHabilidade(Inimigo alvo) {
		
		String textoDeRetorno = "Você usou habilidade: Flecha Divina !!!\n";
		// verifica se tem 30 de recurso, se não tiver retorna erro, 
		// se tiver recurso suficiente aplica a habilidade que da danoBase +10 pontos e ativa a defesa.
				
		if (this.getRecursoAtual() < getCustoRecursoHabilidade()) {
			throw new RecursoInsuficienteException();
			}
				
		textoDeRetorno += alvo.receberDano(this.getDanoBase() +10);
		textoDeRetorno += this.defender();
		this.setRecursoAtual(this.getRecursoAtual() - getCustoRecursoHabilidade());

		// A sugestão para facilitar a programação é fazer apenas uma habilidade por
		// heroi personagem / inimigo.
		return textoDeRetorno;
	}


	@Override
	public String getCaminhoImagem() {
		return "/Imagens/Arqueira.png";
	}
	
	@Override
	public String getNomeRecurso() {
	    return "Foco";
	}
	
	@Override
	public String getDescricaoHabilidade() {
		return "Flecha Divina: causa dano base + 10 e ativa a defesa.";
	}

}
