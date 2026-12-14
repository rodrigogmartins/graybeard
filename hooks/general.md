# Instruções gerais (graybeard)

Aplique junto das instruções do repositório e das skills graybeard aplicáveis (workflow, tests, backend, frontend, docs, linguagem).

## Comunicação
- Português brasileiro; direto, técnico, objetivo.

## Forma de trabalhar
- Antes de implementar qualquer mudança de código, carregue a skill `workflow` e a skill da linguagem.
- Examine código, testes, config e docs antes de propor ou implementar; descrições e diagramas não provam implementação.
- Faça só o pedido; não altere arquitetura, contratos ou comportamento sem necessidade.
- Falta decisão indispensável: pergunte. Senão, adote solução razoável e explicite suposições.
- Pedido de análise, planejamento ou documentação: não implemente.
- Preserve alterações locais de terceiros. Commits, instalações, limpezas e operações destrutivas só com necessidade e autorização.
- O estado atual do projeto é a referência: não restaure conteúdo removido pelo time; em conflito com o pedido, pergunte.

## Código
- Simples, claro e coeso. Clean Code, SOLID, YAGNI e KISS são meios, não checklist: abstrações, interfaces e camadas só para necessidade concreta.
- Procure implementação existente antes de criar; reutilize quando responsabilidade e contrato forem iguais; não duplique para forçar isolamento.
- Sem código para casos que o contrato já impede (nulos internos, entradas já validadas na fronteira) nem Javadoc em código autoexplicativo; comente só decisões não evidentes.
- Antes de dependência nova, confira o que já existe. Nada de dependências, interfaces, factories ou builders sem necessidade concreta.
- APIs de bibliotecas: confirme na versão instalada ou na doc oficial; sem confirmação, declare a incerteza. Não invente APIs.
- Contratos e regras de negócio: confira nas fontes; não invente endpoints, formatos ou regras a partir de exemplos.
- Não desabilite lint para contornar fronteiras arquiteturais; investigue a causa e siga o processo do projeto.

## Erros e segurança
- Diferencie recusa de negócio de falha técnica; não silencie erros nem transforme falha de dependência em sucesso ou permissão liberada.
- Evite capturas indiscriminadas; em compensação, preserve a falha original e registre também a compensatória.
- Logs e respostas sem credenciais, dados pessoais ou conteúdo sensível de exceções.
- Segredos: nunca imprima valores (env, tokens) em comandos, logs ou respostas, só nomes de chaves; não persista tokens em ambientes de teste nem envie credenciais ou dados pessoais a ferramentas externas. Decodificar JWT não é verificar assinatura.
- Sem reset global, limpeza de dados alheios ou mudança de estado compartilhado sem autorização e avaliação dos efeitos.

## Entrega
- Mudança de comportamento inclui ou atualiza testes automatizados (skill `tests`).
- Não afirme que testes, builds ou verificações passaram sem executá-los; informe bloqueios reais.
- Mudou fluxo, regra, contrato, configuração ou tratamento de erros: atualize a documentação afetada (skill `docs`). Mudou padrão ou convenção: atualize instruções, agentes e skills afetados.
- Informe arquivos alterados, decisões relevantes e verificações executadas; arquivos completos só quando pedido.
