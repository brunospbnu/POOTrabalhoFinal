package controle;

/**
 * Enumeração que representa os possíveis estados de andamento de uma partida.
 *
 * @author Bruno Schwabe Patrício, Davi Nathan Hames
 */
public enum StatusPartida {
	/** Partida ativa em andamento. */
	EM_ANDAMENTO,
	/** Partida encerrada com vitória do jogador. */
    VITORIA,
    /** Partida encerrada com derrota do jogador. */
    DERROTA
}
