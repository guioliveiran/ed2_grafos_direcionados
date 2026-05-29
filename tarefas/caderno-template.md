# Caderno de Apropriação — Tarefa T<N>

> Substitua `T<N>` pelo número da tarefa e `<usuario>` pelo seu username.
> Leia `CADERNO-DE-APROPRIACAO.md` na raiz do repositório para regras
> detalhadas e critérios de zeramento de cada seção.

**Aluno:** <seu nome completo>
**Matrícula:** <sua matrícula>
**Data de início:** <YYYY-MM-DD>
**Data de entrega:** <YYYY-MM-DD>

---

## § 1. Dataset autoral

**Tipo de dataset:** <pré-requisitos / projeto pessoal / build pipeline / rede social / citações / imports>

**Origem e processo de coleta:**

<descreva onde os dados vieram. Link, foto da fonte se manual, script
usado se extraiu programaticamente. Tem que ser específico o suficiente
para reproduzir.>

**Schema:**

- **Vértice:** <o que representa>
- **Aresta v → w:** <o que significa>
- **Peso (se houver):** <unidade e o que mede>

**Certificado de unicidade:**

| Métrica            | Valor |
|--------------------|-------|
| V                  |       |
| E                  |       |
| Soma de in-degrees |       |
| Soma de out-degrees|       |
| SHA-256 do arquivo | `<cole o hash aqui>` |

**Três observações feitas à mão ao montar o dataset:**

1. <observação 1>
2. <observação 2>
3. <observação 3>

---

## § 2. Modelagem

**Justificativa da escolha:**

<por que vértice é X e não Y? por que aresta é direcionada nessa direção?
por que esse peso?>

**Três alternativas consideradas e descartadas:**

1. **Alternativa A** — <descrição>. Descartada porque <razão>.
2. **Alternativa B** — <descrição>. Descartada porque <razão>.
3. **Alternativa C** — <descrição>. Descartada porque <razão>.

**Limitações conhecidas do modelo:**

<o que seu modelo NÃO captura bem; situações em que sua modelagem
distorce a realidade.>

---

## § 3. Trace manuscrito

**Algoritmo traçado:** <DirectedCycle / AcyclicLP / KosarajuSharirSCC>

**Subgrafo escolhido (≤ 6 vértices), extraído do meu dataset:**

```
<cole aqui o conteúdo do arquivo data/<usuario>-T<N>-trace.txt no formato Sedgewick>
```

**Imagem do trace manuscrito** (com assinatura e data desenhadas à mão):

![Trace manuscrito](trace-manuscrito.jpg)

> Salve a imagem em `tarefas/T<N>-cadernos/<usuario>-trace.jpg` (ou `.png`).
> Aceita foto de papel ou PNG exportado do Excalidraw.

**Saída do código sobre o mesmo subgrafo:**

```
<cole o output do programa>
```

**Confirmação de consistência:** o trace manuscrito chega a `distTo[<v>] = <valor>`
(ou ao mesmo conjunto de SCCs), batendo com a saída acima.

---

## § 4. Erros vividos

**O bug:**

**(a) Sintoma observado:**
<saída concreta que te alertou>

**(b) Hipótese inicial errada:**
<o que você achou que era>

**(c) Momento da descoberta:**
<como você percebeu a causa real>

**(d) Commit que corrigiu:** `<SHA do commit>`

```bash
git show <SHA>
```

---

## § 5. Resultados específicos sobre o meu dataset

**Saída do programa:**

```
<cole o output bruto da execução sobre data/<usuario>-T<N>.txt>
```

**Três verificações cruzadas:**

1. *Minha implementação reporta X. Verifico manualmente que isso faz
   sentido porque Y no meu dataset.*
2. <…>
3. <…>

**Surpresa:**

<algo que o algoritmo revelou que você não tinha previsto ao montar o
dataset. Seja específico — qual vértice/SCC/caminho te chamou atenção,
e por quê.>

---

## § 6. Counterexample original

**Arquivo:** `data/<usuario>-T<N>-counterexample.txt`

**Conteúdo do counterexample:**

```
<cole o conteúdo no formato Sedgewick>
```

**Alternativa ingênua que falharia:**

<descreva a abordagem alternativa que parece razoável mas falha neste input>

**Por que falha:**

<2-4 frases explicando, citando o seu input específico.>

---

## § 7. Defesa por escrito

**P1.** <pergunta específica sobre o seu dataset/implementação>

> R: <2-4 frases>

**P2.** <…>

> R: <…>

**P3.** <…>

> R: <…>

**P4.** <…>

> R: <…>

**P5.** <…>

> R: <…>

---

## Auto-conferência antes de entregar

- [ ] Hash SHA-256 do §1 bate com o arquivo entregue.
- [ ] Trace manuscrito do §3 tem assinatura + data desenhadas à mão.
- [ ] Saída do código no §3 bate com o trace manuscrito.
- [ ] SHA de commit do §4 existe no histórico git.
- [ ] Counterexample do §6 está em `data/...counterexample.txt`.
- [ ] Perguntas do §7 são específicas (não genéricas).
- [ ] ≥ 6 commits em ≥ 3 dias diferentes.
