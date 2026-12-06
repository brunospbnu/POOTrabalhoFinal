package modelo;

import excecoes.RecursoInsuficienteException;

/**
 * Representa a classe jogável Guerreiro, especializada em alta resistência
 * física e uso do recurso Força para a habilidade Quebra-Guarda.
 *
 * @author Bruno Schwabe Patrício, Davi Nathan Hames
 */

public class Guerreiro extends Personagem {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Constrói um personagem da classe Guerreiro com os atributos especificados.
	 *
	 * @param nome                   nome da classe do personagem
	 * @param danoBase               dano base de ataque
	 * @param vidaMaxima             vida máxima
	 * @param vidaAtual              vida atual
	 * @param recursoAtual           quantidade atual de Força
	 * @param recursoMaximo          capacidade máxima de Força
	 * @param estaDefendendo         indica se inicia em postura de defesa
	 * @param mochila                inventário de poções do personagem
	 * @param custoRecursoHabilidade custo de Força para usar a habilidade especial
	 */
	
	
	public Guerreiro(String nome, int danoBase, int vidaMaxima, int vidaAtual, int recursoAtual,  int recursoMaximo,
			boolean estaDefendendo, Inventario mochila, int custoRecursoHabilidade) {
		
		super(nome, danoBase, vidaMaxima, vidaAtual, recursoAtual, recursoMaximo, estaDefendendo, mochila, custoRecursoHabilidade);
		
	}
	
	
	/**
	 * Executa a habilidade Quebra-Guarda, causando o dobro do {@code danoBase}
	 * no inimigo alvo e consumindo o custo de Força configurado.
	 *
	 * @param alvo inimigo que receberá o golpe
	 * @return relato textual da habilidade e do dano causado
	 * @throws RecursoInsuficienteException se não houver Força suficiente
	 */
	
	@Override
	public String usarHabilidade(Inimigo alvo) throws RecursoInsuficienteException{
		
		String textoDeRetorno = "Você usou habilidade: Quebra-Guarda !!!\n";
		// verifica se tem 20 de recurso, se não tiver retorna erro, 
		// se tiver recurso suficiente aplica a habilidade que da dano em dobro no inimigo e reduz o recurso em 20 pontos.
		
		if (this.getRecursoAtual() < getCustoRecursoHabilidade()) {
			throw new RecursoInsuficienteException();
		}
		
		textoDeRetorno += alvo.receberDano(this.getDanoBase() *2);
		this.setRecursoAtual(this.getRecursoAtual() - getCustoRecursoHabilidade());

		// A sugestão para facilitar a programação é fazer apenas uma habilidade por
		// heroi personagem / inimigo.
		return textoDeRetorno;
	}

	@Override
	public String getCaminhoImagem() {
		return "/Imagens/Cavaleiro.png";
	}
	
	@Override
	public String getNomeRecurso() {
	    return "Força";
	}
	
	@Override
	public String getDescricaoHabilidade() {
		return "Quebra-Guarda: causa o dobro do dano base.";
	}


}
