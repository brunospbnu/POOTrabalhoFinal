package modelo;

import excecoes.RecursoInsuficienteException;

/**
 * Representa a classe jogável Mago, focada em alto dano mágico por meio do
 * recurso Mana e da habilidade Bola de Fogo.
 *
 * @author Bruno Schwabe Patrício, Davi Nathan Hames
 */

public class Mago extends Personagem {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Constrói um personagem da classe Mago com os atributos especificados.
	 *
	 * @param nome                   nome da classe do personagem
	 * @param danoBase               dano base de ataque
	 * @param vidaMaxima             vida máxima
	 * @param vidaAtual              vida atual
	 * @param recursoAtual           quantidade atual de Mana
	 * @param recursoMaximo          capacidade máxima de Mana
	 * @param estaDefendendo         indica se inicia em postura de defesa
	 * @param mochila                inventário de poções do personagem
	 * @param custoRecursoHabilidade custo de Mana para usar a habilidade especial
	 */
	
	public Mago(String nome, int danoBase, int vidaMaxima, int vidaAtual, int recursoAtual, int recursoMaximo,
			boolean estaDefendendo, Inventario mochila,  int custoRecursoHabilidade) {
		super(nome, danoBase, vidaMaxima, vidaAtual, recursoAtual, recursoMaximo, estaDefendendo, mochila, custoRecursoHabilidade);
	}
	
	
	/**
	 * Executa a habilidade Bola de Fogo, causando o triplo do {@code danoBase}
	 * no inimigo alvo e consumindo o custo de Mana configurado.
	 *
	 * @param alvo inimigo que receberá a magia
	 * @return relato textual da habilidade e do dano causado
	 * @throws RecursoInsuficienteException se não houver Mana suficiente
	 */
	
	@Override
	public String usarHabilidade(Inimigo alvo) throws RecursoInsuficienteException {
		
		String textoDeRetorno = "Você usou habilidade: Bola de Fogo !!!\n";
		
		// verifica se tem 40 de recurso, se não tiver retorna erro, 
		// se tiver recurso suficiente aplica a habilidade que da danoBase x 3 de dano.
				
		if (this.getRecursoAtual() < getCustoRecursoHabilidade()) {
			throw new RecursoInsuficienteException();
			}
				
		textoDeRetorno += alvo.receberDano(this.getDanoBase() * 3);
		this.setRecursoAtual(this.getRecursoAtual() - getCustoRecursoHabilidade());

		// A sugestão para facilitar a programação é fazer apenas uma habilidade por
		// heroi personagem / inimigo.
		return textoDeRetorno;
	}


	@Override
	public String getCaminhoImagem() {
		return "/Imagens/Mago.png";
	}
	
	@Override
	public String getNomeRecurso() {
	    return "Mana";
	     
	}
	
	@Override
	public String getDescricaoHabilidade() {
		return "Bola de Fogo: causa o triplo do dano base.";
	}

	
	
}
