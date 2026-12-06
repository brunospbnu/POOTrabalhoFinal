package modelo;

/**
 * Representa o inimigo Esqueleto Arqueiro (Encontro 2), capaz de se regenerar
 * e alternar entre ataques, defesa tática e habilidade especial.
 *
 * @author Bruno Schwabe Patrício, Davi Nathan Hames
 */

public class Esqueleto extends Inimigo {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Constrói o inimigo Esqueleto com os atributos de combate informados.
	 *
	 * @param nome           nome do inimigo
	 * @param danoBase       dano base de ataque
	 * @param vidaMaxima     vida máxima
	 * @param vidaAtual      vida atual
	 * @param estaDefendendo indica se inicia em postura de defesa
	 */
	
	public Esqueleto(String nome, int danoBase, int vidaMaxima, int vidaAtual, boolean estaDefendendo) {
		super(nome, danoBase, vidaMaxima, vidaAtual, estaDefendendo);
	}
	
	
	
	// Ação automatica personalizada
	/**
	 * Define a ação automática do Esqueleto: usa a habilidade especial a cada 3 turnos,
	 * defende em turnos pares quando está com metade da vida ou menos (se ainda não
	 * estiver defendendo) e realiza ataque básico nos demais turnos.
	 *
	 * @param alvo       personagem do jogador
	 * @param turnoAtual número do turno corrente
	 * @return relato textual da ação executada
	 */
	@Override
	public String acaoAutomatica(Personagem alvo, int turnoAtual) {
		
		// texto que anota o que o inimigo fez e retorna para a classe que chamou.
		String textoDeRetorno = "";
		
		
		// a cada 3 turnos usa a habilidade
		if (turnoAtual % 3 == 0) {
			textoDeRetorno += usarHabilidade(alvo);
		}
		// Se estiver com metade da vida ou menos e ainda não estiver defendendo, defende nos turnos pares
		else if (getVidaAtual() <= getVidaMaxima() / 2 && turnoAtual % 2 == 0 && !this.estaDefendendo()) {
			textoDeRetorno += super.defender();
		}

		else {
			textoDeRetorno += super.atacar(alvo);
		}
		
		return textoDeRetorno;
	}

	
	/**
	 * Executa a habilidade Remontagem de Ossos, recuperando 15 pontos de vida
	 * e atacando o alvo na mesma rodada.
	 *
	 * @param alvo personagem do jogador
	 * @return relato textual da habilidade executada
	 */
	
	@Override
	public String usarHabilidade(Personagem alvo) {
		
		String textoDeRetorno = "";
		// nessa habilidade o esqueleto se cura e ataca o inimigo na mesma rodada.
		
		textoDeRetorno += receberCura(15);
		textoDeRetorno += atacar(alvo);

		// A sugestão para facilitar a programação é fazer apenas uma habilidade por
		// heroi personagem / inimigo.
		return "O(a) inimigo: " + this.getNome() + " usou habilidade: Remontagem de ossos\n "+
				textoDeRetorno ;
	}

	@Override
	public int pontosRecompensa() {
		return 300;
	}

	@Override
	public String getCaminhoImagem() {
		return "/Imagens/Esqueleto.png";
	}

}
