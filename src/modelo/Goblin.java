package modelo;

/**
 * Representa o inimigo Goblin Batedor (Encontro 1), que segue a ação automática
 * padrão de {@link Inimigo} e combina defesa e ataque em sua habilidade especial.
 *
 * @author Bruno Schwabe Patrício, Davi Nathan Hames
 */

public class Goblin extends Inimigo {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Constrói o inimigo Goblin com os atributos de combate informados.
	 *
	 * @param nome           nome do inimigo
	 * @param danoBase       dano base de ataque
	 * @param vidaMaxima     vida máxima
	 * @param vidaAtual      vida atual
	 * @param estaDefendendo indica se inicia em postura de defesa
	 */
	
	public Goblin(String nome, int danoBase, int vidaMaxima, int vidaAtual, boolean estaDefendendo) {
		super(nome, danoBase, vidaMaxima, vidaAtual, estaDefendendo);
	}

	
	// A AÇÃO AUTOMATICA DO GOBLIN SERÁ A PADRÂO DA CLASSE MÃE INIMIGO. GOBLIN NÃO VAI APENAS DEFENDER, VAI SEMPRE ATACAR OU USAR HABILIDADE.
	/**
	 * Executa a habilidade Evasiva Malandra, ativando a postura de defesa e
	 * atacando o personagem alvo na mesma rodada.
	 *
	 * @param alvo personagem do jogador
	 * @return relato textual da habilidade executada
	 */
	
	@Override
	public String usarHabilidade(Personagem alvo) {
		
		String textoDeRetorno = "";
		// A sugestão para facilitar a programação é fazer apenas uma habilidade por
		// heroi personagem / inimigo.
		
		// A habilidade ativa a defesa e ataca o alvo na mesma ação.
		
		textoDeRetorno += defender();
		textoDeRetorno += atacar(alvo);
		
		return "O(a) inimigo: " + this.getNome() + " usou habilidade: Evasiva malandra \n" +
							textoDeRetorno ;
	}

	@Override
	public int pontosRecompensa() {
		return 250;
	}

	@Override
	public String getCaminhoImagem() {
		return "/Imagens/Goblin.png";
	}

}
