---
name: java
description: Padrões Java/Spring Boot/Maven - organização de pacotes por domínio e caso de uso, sem var, records/DTOs/enums em arquivos próprios, NamedParameterJdbcTemplate, RestClient, testes JUnit 5/Mockito/AssertJ com givenX_whenY_thenZ. Use ao escrever, revisar ou testar código Java (*.java) ou configuração Spring (pom.xml, application.yaml).
---

# Diretrizes de Java

Complementam as instruções gerais, a skill backend e as instruções específicas
de cada projeto. O modelo arquitetural e as fronteiras entre camadas devem ser
definidos pelo projeto. Não presuma que todo código Java deva seguir uma
arquitetura específica.

## Código e organização

Em código de servidor, carregue também a skill `backend`.

- Use nomes claros, tipos explícitos e métodos pequenos, com uma responsabilidade. Não use `var` em código novo ou modificado.
- Mantenha métodos públicos de caso de uso como orquestradores curtos. Extraia lógica para métodos privados quando melhorar a leitura; não extraia meros repasses ou operações triviais.
- Organize `domain` primeiro por domínio de negócio e depois por caso de uso. Cada caso de uso mantém seus serviços, tipos, repositórios, interfaces e demais componentes exclusivos no próprio pacote ou em subpacotes coesos. Não reproduza uma organização existente que contrarie esse padrão.
- Quando um pacote de caso de uso reunir uma operação secundária com responsabilidade própria, organize os componentes exclusivos dessa operação em um subpacote nomeado pela ação ou fluxo; mantenha no pacote pai apenas os componentes do caso principal e os compartilhados. Não crie subpacotes apenas para separar arquivos sem coesão.
- Exponha cada caso de uso por um serviço com uma operação pública que represente a ação; mantenha etapas internas privadas quando sua extração melhorar a leitura. Não crie métodos privados que apenas repassem a chamada, nem separe operações artificialmente quando constituírem o mesmo caso de uso.
- Componentes compartilhados por casos de uso pertencem ao menor domínio que os possui; conceitos transversais sem domínio proprietário pertencem a `cross`, em pacotes específicos, como `cross.pagination`. Não duplique regras, modelos ou repositórios para forçar isolamento.
- Relacione casos de uso por seus serviços e contratos públicos, sem acoplar consumidores a detalhes internos de outro caso de uso. Quando houver dependências compartilhadas existentes, avalie sua responsabilidade antes de movimentá-las ou criar abstrações.
- Mantenha exceções no pacote `exceptions` do menor domínio ou caso de uso responsável; exceções distintas não devem ser unificadas apenas por terem nomes iguais. Organize testes e documentação pelo mesmo domínio e caso de uso, respeitando testes que abrangem mais de um fluxo.
- Declare records, DTOs e enums em arquivos próprios, no pacote do domínio ou caso de uso correspondente. Não declare esses tipos dentro de controllers, services, repositories, clients, handlers ou outros modelos, mesmo quando privados ou usados em um único lugar.
- Ao delegar trabalho a agentes, inclua explicitamente a regra de manter records, DTOs e enums em arquivos próprios e confira seu cumprimento antes da entrega.
- Antes de mover componentes, verifique consumidores, visibilidade, contratos, transações, configuração do framework, testes e documentação. Preserve o comportamento e evite pacotes genéricos como `utils` ou `common`.
- Não mantenha pacotes genéricos de gestão (`management`) para reunir ações independentes. Ao separar um serviço, atualize consumidores e separe os testes por caso de uso; cenários realmente transversais permanecem no domínio responsável, com nome que descreva o fluxo.

## Stack e persistência

- Use Java 21, Spring Boot e Maven; respeite as versões efetivamente configuradas no `pom.xml`.
- Use `NamedParameterJdbcTemplate` e parâmetros nomeados para SQL, conforme o padrão existente.
- Confira o esquema e o mecanismo efetivo de provisionamento antes de alterar SQL. Não presuma uma ferramenta de migrations sem confirmar no repositório.
- Não apague ou reescreva scripts ou migrations aplicados nem recrie bancos sem avaliar histórico, dados e ambiente.
- Preserve constraints, limites de campos, normalização e regras de unicidade.
- Use Lombok e `RestClient` conforme os padrões existentes. Respeite qualifiers, timeouts e clientes específicos.
- Configurações de execução pertencem a `application.yaml` e às classes de propriedades. Configurações obrigatórias devem continuar falhando na inicialização quando ausentes ou inválidas.
- Configuração própria da aplicação usa sempre `@ConfigurationProperties` com record, uma classe por prefixo ou funcionalidade (não uma por propriedade), mesmo com uma única propriedade. Valide no construtor compacto ou com `@Validated` quando `spring-boot-starter-validation` já existir. `@Value` só para expressões SpEL ou em testes.
- Não reintroduza credenciais padrão inseguras.
- Antes de adicionar dependências, verifique o `pom.xml`, o Java e o Spring existentes. Não adicione interfaces, factories, builders ou camadas sem necessidade concreta.

## Testes Java

Carregue também a skill `tests` (regras gerais de testes).

- Use JUnit 5, Mockito e AssertJ quando já estiverem disponíveis no projeto. Testes unitários não devem fazer chamadas reais à rede, ao banco ou a serviços externos.
- Use nomes `givenCondition_whenAction_thenExpectedResult` e seções `// Arrange`, `// Act`, `// Assert`, conforme o padrão do projeto. Declare tipos explicitamente.
- Inclua testes de integração para regras e casos de borda que envolvam persistência, atomicidade ou integração entre camadas. Use as ferramentas e os perfis de teste existentes.
- Nos testes de integração, confira transações e inicialização do Spring, além dos resultados do caso de uso.
- Em mudanças estruturais, execute as verificações arquiteturais disponíveis e os testes dos consumidores afetados.
