# Guardiões da Relíquia

Projeto acadêmico desenvolvido em **Java (Swing)** seguindo a arquitetura **MVC (Model-View-Controller)**, com foco em Programação Orientada a Objetos, polimorfismo rigoroso (sem uso de `instanceof` na lógica de domínio), persistência segura em disco, testes automatizados com **JUnit 5** e documentação **Javadoc**.

**Autores:**
* Bruno Schwabe Patrício
* Davi Nathan Hames

---

## 1. Visão Geral do Jogo

Em **Guardiões da Relíquia**, o jogador informa seu nome, escolhe uma entre três classes jogáveis (**Guerreiro**, **Mago** ou **Arqueiro**) e enfrenta uma campanha sequencial de **3 encontros** em combate por turnos até derrotar o chefe final (**Bruxa Sombria**).

Durante a jornada, é possível gerenciar vida, recurso especial da classe e poções de cura, salvar o progresso de forma segura ao final de cada encontro e registrar a pontuação final no ranking local.

---

## 2. Arquitetura do Projeto (MVC)

O código-fonte está organizado em cinco pacotes principais dentro de `src/`:

* **`modelo`**: Regras de domínio e entidades do jogo (`Entidade`, `Personagem`, `Guerreiro`, `Mago`, `Arqueiro`, `Inimigo`, `Goblin`, `Esqueleto`, `Bruxa`, `Inventario` e `Jogador`).
* **`controle`**: Orquestração de partidas, persistência e classificação (`Partida`, `GerenciadorDeSave`, `Ranking` e `StatusPartida`).
* **`visao`**: Interface gráfica responsiva em Java Swing (`Menu`, `InserirNome`, `NovaPartida`, `Partida`, `Ranking`, `PainelFundo`, `BotaoImagem` e `LabelImagem`).
* **`excecoes`**: Exceções customizadas de validação de domínio (`NomeInvalidoException`, `ObjetoNuloException`, `RecursoInsuficienteException`, `ValorMenorQue0Exception` e `ValorMenorQue1Exception`).
* **`testes`**: Suíte de testes automatizados com JUnit 5 (`GuardioesDaReliquiaTest`).

---

## 3. Classes Jogáveis e Inimigos

Todos os heróis iniciam a partida com um inventário contendo **2 poções de cura** (cada poção restaura **20 pontos de vida**, respeitando o limite de vida máxima).

### Heróis (`modelo.Personagem`)

| Classe | Vida Máx. | Dano Base | Recurso | Máx. Recurso | Custo da Habilidade | Habilidade Especial |
| :--- | :---: | :---: | :---: | :---: | :---: | :--- |
| **Guerreiro** | 150 | 25 | Força | 30 | 20 | **Quebra-Guarda:** causa o dobro do dano base (`danoBase * 2`). |
| **Mago** | 80 | 15 | Mana | 100 | 40 | **Bola de Fogo:** causa o triplo do dano base (`danoBase * 3`). |
| **Arqueiro** | 100 | 20 | Foco | 50 | 15 | **Flecha Divina:** causa `danoBase + 10` e ativa a postura de defesa. |

### Inimigos (`modelo.Inimigo`)

| Encontro | Inimigo | Vida Máx. | Dano Base | Recompensa | Comportamento Automático e Habilidade |
| :---: | :--- | :---: | :---: | :---: | :--- |
| **1** | **Goblin Batedor** | 30 | 5 | 250 pts | A cada 3 turnos usa **Evasiva Malandra** (ativa defesa e ataca). Nos demais turnos, ataca. |
| **2** | **Esqueleto Arqueiro** | 45 | 10 | 300 pts | A cada 3 turnos usa **Remontagem de Ossos** (cura 15 de vida e ataca). Se estiver com $\le 50\%$ de vida em turnos pares (sem defesa ativa), defende. Nos demais turnos, ataca. |
| **3 (Chefe)** | **Bruxa Sombria** | 80 | 15 | 400 pts | A cada 2 turnos usa **Cura do Submundo** (ativa defesa, cura 20 de vida e ataca). Se estiver com $\le 50\%$ de vida em turnos divisíveis por 7 (sem defesa ativa), defende. Nos demais turnos, ataca. |

---

## 4. Regras de Combate e Fórmula de Pontuação

### Combate
* **Ataque Básico:** aplica o `danoBase` da entidade atacante ao alvo.
* **Defesa:** ativa `estaDefendendo = true`. Ao receber um ataque com dano $\ge 2$, o dano efetivo é reduzido pela metade (divisão inteira `valor / 2`) e o estado de defesa expira imediatamente.
* **Limites Vitais:** a vida atual nunca fica negativa (mínimo `0`) e nenhuma cura ultrapassa a `vidaMaxima`.
* **Poções entre encontros:** após derrotar o inimigo atual, o jogador pode consumir poções antes de avançar para o próximo encontro.

### Cálculo da Pontuação Final (`controle.Partida.calcularPontuacaoFinal`)
* **Em caso de Vitória:**
  $$\text{Pontuação Final} = 200 + (\text{Poções Restantes} \times 25) + \sum \text{Recompensa dos Inimigos} + \max(0,\ 500 - 10 \times \text{Turnos Usados})$$
  * Bônus de vitória: **200 pontos**.
  * Bônus por poção restante: **25 pontos** por unidade.
  * Soma das recompensas dos 3 inimigos derrotados: **950 pontos** (`250 + 300 + 400`).
  * Bônus de eficiência de turnos: inicia em **500 pontos** e reduz **10 pontos** por turno utilizado (mínimo `0`).
* **Em caso de Derrota:** a pontuação final registrada é **0**.

---

## 5. Persistência Segura e Formato dos Arquivos

Tanto o salvamento da partida quanto o ranking utilizam **gravação atômica segura via arquivo temporário**:
1. Os dados são gravados integralmente em um arquivo `.tmp` (`partidaSalva.tmp` ou `ranking.tmp`).
2. Somente após a conclusão sem erros, o arquivo temporário substitui o arquivo oficial por meio de `Files.move(..., REPLACE_EXISTING, ATOMIC_MOVE)` (com fallback para `REPLACE_EXISTING` caso o sistema de arquivos não suporte movimentação atômica).
3. Em caso de falha durante a escrita, o arquivo temporário é removido e o arquivo anterior permanece intacto.

### Salvamento de Partida (`partidaSalva.dat`)
* **Regra de negócio:** o salvamento só é permitido ao final de um encontro (quando o inimigo atual está com vida igual a `0`).
* **Formato:** arquivo binário serializado (`ObjectOutputStream`) contendo:
  1. Assinatura UTF: `GUARDIOES_DA_RELIQUIA_SAVE`
  2. Versão do formato (`int`): `1`
  3. Objeto serializado `controle.Partida`
* Ao carregar, o `GerenciadorDeSave` valida assinatura, versão, tipo do objeto e consistência dos campos obrigatórios antes de retornar a partida.

### Ranking (`ranking.txt`)
* **Formato:** arquivo de texto legível em **UTF-8**, utilizando `;` como separador de colunas:
  ```text
  GUARDIOES_DA_RELIQUIA_RANKING;1
  NOME;CLASSE;PONTUACAO;RESULTADO
  Bruno;Guerreiro;1550;Vitória
  Davi;Mago;1490;Vitória
  ```
* **Ordenação e Desempate (Bubble Sort):**
  1. **Maior pontuação** (ordem decrescente).
  2. **Resultado:** `Vitória` antes de `Derrota`.
  3. **Nome do jogador:** ordem alfabética crescente (ignorando maiúsculas/minúsculas).

---

## 6. Testes Automatizados (JUnit 5)

A classe `testes.GuardioesDaReliquiaTest` executa **14 testes automatizados** sem dependência da interface gráfica (10 casos obrigatórios da matriz + 4 testes adicionais de limites e ranking), utilizando `@TempDir` para isolar operações de disco:

* **Casos Positivos (1 a 5):** inicialização válida de partida/inventário, cálculo de dano em ataque, redução e expiração de defesa, polimorfismo em `usarHabilidade` com consumo de recurso, e salvar/carregar partida preservando o estado completo.
* **Casos Negativos (6 a 10):** rejeição de atributos inválidos no construtor, recusa de habilidade sem recurso sem alterar estado/turno, uso de poção com estoque vazio, recusa de arquivo de save corrompido preservando a partida em memória, e bloqueio de ações após vitória/derrota.
* **Testes Extras (11 a 14):** limite de cura na vida máxima, dano excessivo zerando vida sem negativar, transição entre encontros e ordenação/desempate/persistência do ranking.

---

## 7. Documentação (Javadoc)

A documentação completa das classes e métodos públicos está disponível em HTML na pasta `doc/`. Para consultá-la, abra o arquivo:

```text
doc/index.html
```

---

## 8. Como Executar

### Pré-requisitos
* **Java 21** (JDK ou JRE instalado e configurado no `PATH`).

### Executando pelo arquivo `.jar`
No terminal ou Prompt de Comando, navegue até a pasta onde o executável está localizado e rode:

```bash
java -jar GuardioesDaReliquia.jar
```

### Executando e rodando os testes pelo Eclipse
1. Importe o projeto `POOTrabalhoFinal` no Eclipse.
2. **Para jogar:** clique com o botão direito em `src/visao/Menu.java` → **Run As** → **Java Application**.
3. **Para rodar os testes:** clique com o botão direito em `src/testes/GuardioesDaReliquiaTest.java` → **Run As** → **JUnit Test**.