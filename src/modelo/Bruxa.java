package modelo;

/**
 * Representa o inimigo chefe Bruxa Sombria (Encontro 3), com comportamento
 * automático agressivo e habilidade que combina defesa, cura e ataque.
 *
 * @author Bruno Schwabe Patrício, Davi Nathan Hames
 */

public class Bruxa extends Inimigo {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Constrói o inimigo Bruxa com os atributos de combate informados.
	 *
	 * @param nome           nome do inimigo
	 * @param danoBase       dano base de ataque
	 * @param vidaMaxima     vida máxima
	 * @param vidaAtual      vida atual
	 * @param estaDefendendo indica se inicia em postura de defesa
	 */
	
	public Bruxa(String nome, int danoBase, int vidaMaxima, int vidaAtual, boolean estaDefendendo) {
		super(nome, danoBase, vidaMaxima, vidaAtual, estaDefendendo);
	}

	// AÇÃO PERSONALIZADA DA BRUXA:
	/**
	 * Define a ação automática da Bruxa: usa a habilidade especial a cada 2 turnos,
	 * defende se estiver com metade da vida ou menos em turnos divisíveis por 7
	 * (caso ainda não esteja defendendo) e ataca nos demais turnos.
	 *
	 * @param alvo       personagem do jogador
	 * @param turnoAtual número do turno corrente
	 * @return relato textual da ação executada
	 */
	@Override
	public String acaoAutomatica(Personagem alvo, int turnoAtual) {
		
		// texto que anota o que o inimigo fez e retorna para a classe que chamou.
		String textoDeRetorno = "";
		
		
		// a cada 2 turnos usa a habilidade
		if (turnoAtual % 2 == 0) {
			textoDeRetorno += usarHabilidade(alvo);
		}
		// Se estiver com metade da vida ou menos e ainda não estiver defendendo, defende se o turno for divisivel por 7.
		else if (getVidaAtual() <= getVidaMaxima() / 2 && turnoAtual % 7 == 0 && !this.estaDefendendo()) {
			textoDeRetorno += super.defender();
		}

		else {
			textoDeRetorno += super.atacar(alvo);
		}
		
		return textoDeRetorno;
	}
	
	/**
	 * Executa a habilidade Cura do Submundo, ativando a defesa, recuperando 20
	 * pontos de vida e atacando o alvo na mesma rodada.
	 *
	 * @param alvo personagem do jogador
	 * @return relato textual da habilidade executada
	 */
	
	@Override
	public String usarHabilidade(Personagem alvo) {
		String textoDeRetorno = "";
		
		
		// nessa habilidade a bruxa ativa a defesa, recebe cura e ataca na mesma rodada.
		textoDeRetorno += defender();
		textoDeRetorno += receberCura(20);
		textoDeRetorno += atacar(alvo);

		// A sugestão para facilitar a programação é fazer apenas uma habilidade por
		// heroi personagem / inimigo.
		return "O(a) inimigo: " + this.getNome() + " usou habilidade: Cura do Submundo.\n"+
		textoDeRetorno ;
	}

	@Override
	public int pontosRecompensa() {
		return 400;
	}

	@Override
	public String getCaminhoImagem() {
		return "/Imagens/Bruxa.png";
	}

}
