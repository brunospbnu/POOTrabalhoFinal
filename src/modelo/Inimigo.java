package modelo;

/**
 * Classe abstrata que representa os inimigos enfrentados durante a partida.
 * Define o comportamento automático de turno e o contrato de recompensa em pontos.
 *
 * @author Bruno Schwabe Patrício, Davi Nathan Hames
 */


public abstract class Inimigo extends Entidade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Inicializa os atributos de combate do inimigo.
	 *
	 * @param nome           nome do inimigo
	 * @param danoBase       dano base de ataque
	 * @param vidaMaxima     vida máxima
	 * @param vidaAtual      vida atual
	 * @param estaDefendendo indica se inicia defendendo
	 */
	public Inimigo(String nome, int danoBase, int vidaMaxima, int vidaAtual, boolean estaDefendendo) {
		super(nome, danoBase, vidaMaxima, vidaAtual, estaDefendendo);
	}
	
	
	/**
	 * Executa a ação automática do inimigo no turno. Por padrão, utiliza sua
	 * habilidade especial a cada 3 turnos e realiza ataque básico nos demais.
	 *
	 * @param alvo       personagem do jogador
	 * @param turnoAtual número do turno corrente da partida
	 * @return relato textual da ação executada pelo inimigo
	 */
	public String acaoAutomatica(Personagem alvo, int turnoAtual) {
		
		// texto que anota o que o inimigo fez e retorna para a classe que chamou.
		String textoDeRetorno = "";
		
		
		// a cada 3 turnos usa a habilidade
		if (turnoAtual % 3 == 0) {
			textoDeRetorno += usarHabilidade(alvo);
		}

		else {
			textoDeRetorno += super.atacar(alvo);
		}
		
		return textoDeRetorno;
	}
	
	
	/**
	 * Executa a habilidade especial própria da subclasse de inimigo.
	 *
	 * @param alvo personagem alvo da habilidade
	 * @return relato textual da habilidade executada
	 */
	public abstract String usarHabilidade(Personagem alvo);
	
	
	/**
	 * Retorna a quantidade de pontos concedida ao jogador ao derrotar este inimigo.
	 *
	 * @return pontuação de recompensa
	 */
	public abstract int pontosRecompensa();
	
	public abstract String getCaminhoImagem();

}
