---
name: backend
description: Padrões de backend independentes de linguagem - organização transport/cross/domain, contratos HTTP (rotas, PaginatedResponse, ItemResponse, envelopes de erro, lotes), segurança e exploração manual. Use ao projetar, implementar ou revisar código de servidor, APIs ou mensageria.
---

# Diretrizes de backend

Complementam as instruções gerais e as específicas da linguagem e do projeto.

## Organização

- Identifique a arquitetura adotada pelo projeto a partir de documentação e código. Não presuma nem imponha Clean Architecture, MVC ou outro modelo; registre o modelo e as fronteiras relevantes nas instruções específicas do projeto quando estiverem definidos.
- Preserve `transport` para entradas e saídas HTTP ou mensagens e `cross` para integrações e funcionalidades transversais. Repositórios e clientes específicos podem permanecer no domínio ou caso de uso responsável; não mova infraestrutura nem altere arquitetura apenas para padronizar nomes.
- Organize adapters em `transport/<protocolo>/<domínio>/<caso-de-uso>`, como `transport/api/users/login` ou `transport/messaging/users/registration`. Mantenha cada controller e listener focado em um caso de uso; se um adapter existente reunir ações independentes, separe-o em adapters próprios sem alterar rotas, formatos de mensagem ou comportamento. Coloque tipos exclusivos junto ao caso de uso e mantenha tipos compartilhados no menor pacote de domínio que os atende.

## Contratos HTTP

- Antes de criar ou alterar rotas, confira a história e os contratos existentes. Coloque o identificador do recurso no path quando a operação estiver associada a um recurso específico; use query parameters para filtros e paginação e o body para os dados da operação.
- Prefira caminhos orientados a recursos, sem verbos desnecessários, e métodos HTTP coerentes: `GET` para consulta, `POST` para criação ou atribuição e `DELETE` para remoção. Operações em lote podem receber uma lista no body; não presuma que `DELETE` em lote dispense body.
- Não substitua rotas existentes nem mantenha aliases automaticamente: confirme compatibilidade e consumidores antes de mudar contratos. Não invente regras ou formatos de retorno a partir de exemplos de URL.
- Em lotes, esclareça os resultados por item, os identificadores dos erros, contagens, idempotência e o comportamento quando todos os itens falham. Diferencie o total processado com sucesso das alterações efetivamente realizadas e da contagem de registros persistidos.
- Não antecipe filtros, campos de ordenação ou parâmetros que o requisito não pede.
- Em listagens e contagens, defina explicitamente os filtros, paginação e tratamento de registros inativos ou removidos por soft delete, além do efeito do status de entidades relacionadas. Atualize testes, documentação e chamadas afetadas ao alterar o contrato.
- Listagens HTTP usam `PaginatedResponse<T>`: `data` tipado com o nome da coleção e `pagination` na raiz (`limit`, `offset`, `hasNextPage`, `ordering`), obrigatório no sucesso inclusive vazio. Limit de 1 a 50, padrão 10; offset não negativo, padrão 0; consulte `limit + 1`, sem `COUNT`. Aceite `orderBy` e `orientation` (`ASC` ou `DESC`) opcionais, valide `orderBy` contra uma lista permitida específica da rota, só com os campos que o requisito pede (sem requisito, um único campo padrão estável) e devolva a ordenação efetiva em `pagination.ordering` (`field`, `orientation`). Preserve ordenações padrão, desempates estáveis e semântica coerente de comparação; ordene status por códigos estáveis e não use dados de coleções aninhadas para ordenar o item externo paginado.
- Consultas individuais de entidades usam `ItemResponse<T>`, sem paginação, com `data` tipado contendo o nome do item (por exemplo, `user`). Não aplique envelopes a protocolos externos ou resultados de comandos sem requisito específico.
- Nos envelopes, sucesso omite `errors`; falha retorna somente `errors: [{code, message}]`, omitindo `data` e `pagination`. Preserve códigos estáveis e use mensagens em português brasileiro nos retornos e logs autorais da aplicação, sem expor conteúdo sensível de exceções. Repasse essas regras aos agentes delegados.

## Erros e segurança

- Use mensagens em português brasileiro nos retornos e logs autorais, preserve códigos e formatos de erro estáveis e não registre senhas, tokens, chaves ou outros segredos.
- Em fluxos de autenticação, evite enumeração de usuários: quando o contrato definir uma resposta genérica, mantenha status e corpo iguais entre recusas equivalentes e registre a causa sem dados sensíveis.

## Exploração manual e fluxos assíncronos

- Toda funcionalidade criada ou alterada deve manter suporte à exploração manual do caso de uso: preparação reproduzível com dados sintéticos isolados por execução, chamadas em etapas e roteiro curto com resultados esperados e evidências observáveis. Reutilize a documentação e os preparadores existentes no projeto.
- Em fluxos assíncronos, encaminhamento à fila não comprova processamento concluído. Consulte a condição esperada com prazo limitado e erro explícito, sem pausas fixas como prova de sucesso.
