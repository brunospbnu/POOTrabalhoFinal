package testes;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import controle.GerenciadorDeSave;
import controle.Partida;
import controle.Ranking;
import controle.StatusPartida;
import excecoes.RecursoInsuficienteException;
import modelo.Arqueiro;
import modelo.Goblin;
import modelo.Guerreiro;
import modelo.Inimigo;
import modelo.Inventario;
import modelo.Jogador;
import modelo.Mago;
import modelo.Personagem;

class GuardioesDaReliquiaTest {

	// =========================================================================
	// CASOS POSITIVOS OBRIGATÓRIOS (1 a 5)
	// =========================================================================

	@Test
	@DisplayName("Caso 1 (Positivo): Construção válida inicializa atributos e inventário corretamente")
	void caso01_construcaoValidaInicializaAtributosEInventario() {
		Partida partida = new Partida("Bruno", 0); // 0 = Guerreiro

		assertEquals("Bruno", partida.getJogadorPartida().getNomeJogador());
		assertEquals("Guerreiro", partida.getJogadorPartida().getClassePersonagem());
		assertEquals(StatusPartida.EM_ANDAMENTO, partida.getStatusPartida());
		assertEquals(1, partida.getEncontroAtual());
		assertEquals(1, partida.getTurnoAtual());

		Personagem heroi = partida.getPersonagemPartida();
		assertEquals("Guerreiro", heroi.getNome());
		assertEquals(25, heroi.getDanoBase());
		assertEquals(150, heroi.getVidaMaxima());
		assertEquals(150, heroi.getVidaAtual());
		assertEquals(30, heroi.getRecursoMaximo());
		assertEquals(30, heroi.getRecursoAtual());
		assertEquals(20, heroi.getCustoRecursoHabilidade());
		assertNotNull(heroi.getInventario());
		assertEquals(2, heroi.getInventario().getQtdPocoes());
	}

	@Test
	@DisplayName("Caso 2 (Positivo): Ataque calcula o dano e atualiza a vida conforme a regra")
	void caso02_ataqueCalculaDanoEAtualizaVida() {
		Inventario inv = new Inventario(2);
		Personagem guerreiro = new Guerreiro("Guerreiro", 25, 150, 150, 30, 30, false, inv, 20);
		Inimigo goblin = new Goblin("Goblin Batedor", 5, 30, 30, false);

		guerreiro.atacar(goblin);

		// Goblin tinha 30 de vida e recebeu 25 de dano base -> deve ficar com 5
		assertEquals(5, goblin.getVidaAtual());
	}

	@Test
	@DisplayName("Caso 3 (Positivo): Defesa reduz o próximo dano e depois expira")
	void caso03_defesaReduzProximoDanoEDepoisExpira() {
		Inventario inv = new Inventario(2);
		Personagem guerreiro = new Guerreiro("Guerreiro", 25, 150, 150, 30, 30, false, inv, 20);

		guerreiro.defender();

		// 1º ataque recebido (com defesa ativa): dano de 20 deve ser reduzido
		int vidaAntesPrimeiroGolpe = guerreiro.getVidaAtual();
		guerreiro.receberDano(20);
		int danoSofridoComDefesa = vidaAntesPrimeiroGolpe - guerreiro.getVidaAtual();
		assertTrue(danoSofridoComDefesa < 20, "A defesa deve reduzir o dano do primeiro golpe.");

		// 2º ataque recebido (defesa já expirou): dano de 20 deve ser integral
		int vidaAntesSegundoGolpe = guerreiro.getVidaAtual();
		guerreiro.receberDano(20);
		int danoSofridoSemDefesa = vidaAntesSegundoGolpe - guerreiro.getVidaAtual();
		assertEquals(20, danoSofridoSemDefesa, "Após um golpe, a defesa deve expirar.");
		
		/*
		 * O terceiro parâmetro do assertEquals(esperado, obtido, mensagem) é uma mensagem personalizada de falha (opcional).
		 * Quando o teste passa: esse texto é ignorado e não aparece em lugar nenhum.
		 * Quando o teste falha: o JUnit exibe essa frase no relatório de erro junto com os valores, 
		 * facilitando identificar o motivo sem precisar abrir o código na hora.
		 * 
		 */
	}

	@Test
	@DisplayName("Caso 4 (Positivo): Habilidade via referência abstrata aplica comportamento da subclasse e consome recurso")
	void caso04_habilidadeViaReferenciaAbstrataAplicaPolimorfismoEConsomeRecurso() {
		Inventario inv = new Inventario(2);
		// Referência do tipo abstrato Personagem apontando para subclasse Mago
		Personagem heroi = new Mago("Mago", 15, 80, 80, 100, 100, false, inv, 40);
		Inimigo alvo = new Goblin("Alvo de Teste", 5, 100, 100, false);

		heroi.usarHabilidade(alvo);

		// Mago causa danoBase * 3 (15 * 3 = 45) e consome 40 de mana (100 - 40 = 60)
		assertEquals(55, alvo.getVidaAtual());
		assertEquals(60, heroi.getRecursoAtual());
	}

	@Test
	@DisplayName("Caso 5 (Positivo): Salvar e carregar preserva o estado completo de uma partida em andamento")
	void caso05_salvarECarregarPreservaEstadoCompleto(@TempDir Path pastaTemp) throws Exception {
		Partida partidaOriginal = new Partida("Bruno", 2); // Arqueiro

		// Derrota o 1º inimigo (Goblin) para poder salvar ao fim do encontro
		while (partidaOriginal.getInimigoAtual().getVidaAtual() > 0) {
			partidaOriginal.executarAcaoTurno(1);
		}

		GerenciadorDeSave gerenciador = new GerenciadorDeSave(pastaTemp.toString());
		gerenciador.salvarPartida(partidaOriginal);

		Partida partidaCarregada = gerenciador.carregarPartida();

		assertNotNull(partidaCarregada);
		assertEquals(partidaOriginal.getJogadorPartida().getNomeJogador(),
				partidaCarregada.getJogadorPartida().getNomeJogador());
		assertEquals(partidaOriginal.getPersonagemPartida().getNome(),
				partidaCarregada.getPersonagemPartida().getNome());
		assertEquals(partidaOriginal.getPersonagemPartida().getVidaAtual(),
				partidaCarregada.getPersonagemPartida().getVidaAtual());
		assertEquals(partidaOriginal.getPersonagemPartida().getRecursoAtual(),
				partidaCarregada.getPersonagemPartida().getRecursoAtual());
		assertEquals(partidaOriginal.getInimigoAtual().getVidaAtual(),
				partidaCarregada.getInimigoAtual().getVidaAtual());
		assertEquals(partidaOriginal.getEncontroAtual(), partidaCarregada.getEncontroAtual());
		assertEquals(partidaOriginal.getTurnoAtual(), partidaCarregada.getTurnoAtual());
		assertEquals(partidaOriginal.getStatusPartida(), partidaCarregada.getStatusPartida());
	}

	// =========================================================================
	// CASOS NEGATIVOS OBRIGATÓRIOS (6 a 10)
	// =========================================================================

	@Test
	@DisplayName("Caso 6 (Negativo): Construtor rejeita atributo obrigatório inválido")
	void caso06_construtorRejeitaAtributoInvalido() {
		// Nome vazio no construtor da Partida / Jogador
		assertThrows(IllegalArgumentException.class, () -> {
			new Partida("   ", 0);
		});

		// Opção de classe inexistente
		assertThrows(IllegalArgumentException.class, () -> {
			new Partida("Bruno", 99);
		});
	}

	@Test
	@DisplayName("Caso 7 (Negativo): Habilidade sem recurso é recusada sem mudar estado nem consumir turno")
	void caso07_habilidadeSemRecursoRecusadaSemMudarEstadoNemTurno() {
		Partida partida = new Partida("Bruno", 0); // Guerreiro (custo = 20)
		partida.getPersonagemPartida().setRecursoAtual(5); // Menos que o custo

		int vidaInimigoAntes = partida.getInimigoAtual().getVidaAtual();
		int turnoAntes = partida.getTurnoAtual();
		int recursoAntes = partida.getPersonagemPartida().getRecursoAtual();

		assertThrows(RecursoInsuficienteException.class, () -> {
			partida.executarAcaoTurno(4); // 4 = usar habilidade
		});

		assertEquals(vidaInimigoAntes, partida.getInimigoAtual().getVidaAtual());
		assertEquals(turnoAntes, partida.getTurnoAtual());
		assertEquals(recursoAntes, partida.getPersonagemPartida().getRecursoAtual());
	}

	@Test
	@DisplayName("Caso 8 (Negativo): Uso de poção com estoque vazio é recusado sem efeitos")
	void caso08_usoDePocaoComEstoqueVazioRecusadoSemEfeitos() {
		Inventario inventarioVazio = new Inventario(0);
		Personagem arqueiro = new Arqueiro("Arqueiro", 20, 100, 50, 50, 50, false, inventarioVazio, 15);

		int vidaAntes = arqueiro.getVidaAtual();
		String retorno = arqueiro.tomarPocao();

		assertEquals(vidaAntes, arqueiro.getVidaAtual());
		assertEquals(0, arqueiro.getInventario().getQtdPocoes());
		assertTrue(retorno.toLowerCase().contains("não conseguiu"));
	}

	@Test
	@DisplayName("Caso 9 (Negativo): Arquivo corrompido ou inconsistente é recusado e preserva a partida atual")
	void caso09_arquivoCorrompidoRecusadoEPreservaPartidaAtual(@TempDir Path pastaTemp) throws Exception {
		Partida partidaAtual = new Partida("Bruno", 1); // Mago em andamento
		int vidaOriginal = partidaAtual.getPersonagemPartida().getVidaAtual();

		// Cria um arquivo partidaSalva.dat corrompido no diretório temporário
		Path arquivoCorrompido = pastaTemp.resolve("partidaSalva.dat");
		Files.write(arquivoCorrompido, "CONTEUDO_CORROMPIDO_INVALIDO".getBytes(StandardCharsets.UTF_8));

		GerenciadorDeSave gerenciador = new GerenciadorDeSave(pastaTemp.toString());

		assertThrows(IOException.class, () -> {
			gerenciador.carregarPartida();
		});

		// A partida em memória permanece intacta
		assertEquals(StatusPartida.EM_ANDAMENTO, partidaAtual.getStatusPartida());
		assertEquals(vidaOriginal, partidaAtual.getPersonagemPartida().getVidaAtual());
	}

	@Test
	@DisplayName("Caso 10 (Negativo): Ação após vitória ou derrota é bloqueada e mantém o estado final")
	void caso10_acaoAposFimDeJogoBloqueadaEMantemEstadoFinal() {
		Partida partida = new Partida("Bruno", 0);
		partida.setStatusPartida(StatusPartida.VITORIA);

		int turnoFinal = partida.getTurnoAtual();
		int vidaInimigoFinal = partida.getInimigoAtual().getVidaAtual();

		assertThrows(IllegalArgumentException.class, () -> {
			partida.executarAcaoTurno(1);
		});

		assertEquals(StatusPartida.VITORIA, partida.getStatusPartida());
		assertEquals(turnoFinal, partida.getTurnoAtual());
		assertEquals(vidaInimigoFinal, partida.getInimigoAtual().getVidaAtual());
	}

	// =========================================================================
	// TESTES ADICIONAIS DE LIMITES E RANKING (RECOMENDADOS NO ENUNCIADO)
	// =========================================================================

	@Test
	@DisplayName("Extra 1: Cura com poção respeita o limite de vida máxima")
	void extra01_curaNaoUltrapassaVidaMaxima() {
		Inventario inv = new Inventario(2);
		Personagem guerreiro = new Guerreiro("Guerreiro", 25, 150, 145, 30, 30, false, inv, 20);

		guerreiro.tomarPocao(); // Cura 20, mas vida máxima é 150

		assertEquals(150, guerreiro.getVidaAtual());
		assertEquals(1, guerreiro.getInventario().getQtdPocoes());
	}

	@Test
	@DisplayName("Extra 2: Dano excessivo zera a vida sem deixar valor negativo")
	void extra02_danoExcessivoZeraVidaSemFicarNegativa() {
		Inimigo goblin = new Goblin("Goblin Batedor", 5, 30, 30, false);

		goblin.receberDano(999);

		assertEquals(0, goblin.getVidaAtual());
	}

	@Test
	@DisplayName("Extra 3: Transição de encontro avança corretamente para o próximo inimigo")
	void extra03_transicaoDeEncontroAvancaInimigo() {
		Partida partida = new Partida("Bruno", 0);
		assertEquals(1, partida.getEncontroAtual());
		assertEquals("Goblin Batedor", partida.getInimigoAtual().getNome());

		partida.avancarEncontro();

		assertEquals(2, partida.getEncontroAtual());
		assertEquals("Esqueleto Arqueiro", partida.getInimigoAtual().getNome());
	}

	@Test
	@DisplayName("Extra 4: Ranking ordena por pontuação, aplica desempate e persiste em arquivo")
	void extra04_rankingOrdenacaoDesempateEPersistencia(@TempDir Path pastaTemp) throws Exception {
		Ranking ranking = new Ranking(pastaTemp.toString());

		Jogador j1 = new Jogador("Carlos", 500); // nome, pontuação.
		j1.setClassePersonagem("Mago");
		Jogador j2 = new Jogador("Ana", 500);
		j2.setClassePersonagem("Arqueiro");
		Jogador j3 = new Jogador("Bruno", 500);
		j3.setClassePersonagem("Guerreiro");
		Jogador j4 = new Jogador("Davi", 800);
		j4.setClassePersonagem("Mago");

		ranking.addPontuacaoJogador(j1, "Derrota");
		ranking.addPontuacaoJogador(j2, "Vitória");
		ranking.addPontuacaoJogador(j3, "Vitória");
		ranking.addPontuacaoJogador(j4, "Vitória");
		ranking.salvarNoArquivo();

		Ranking rankingCarregado = new Ranking(pastaTemp.toString());
		rankingCarregado.carregarDoArquivo();
		List<Jogador> lista = rankingCarregado.getJogadores();

		assertEquals(4, lista.size());
		// 1º Davi (800 pontos)
		assertEquals("Davi", lista.get(0).getNomeJogador());
		// 2º Ana (500 pontos, Vitória, ordem alfabética antes de Bruno)
		assertEquals("Ana", lista.get(1).getNomeJogador());
		// 3º Bruno (500 pontos, Vitória)
		assertEquals("Bruno", lista.get(2).getNomeJogador());
		// 4º Carlos (500 pontos, Derrota)
		assertEquals("Carlos", lista.get(3).getNomeJogador());
	}

}