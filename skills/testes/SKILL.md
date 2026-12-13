---
name: testes
description: Padrões de testes independentes de linguagem - cenários derivados do requisito, cobertura de sucesso/falha/limites/efeitos colaterais, testes focais vs jornadas, ferramentas de preparação, escopo de verificação. Use ao escrever, alterar, revisar ou executar testes.
---

# Testes e validação

- Toda mudança de comportamento deve incluir ou atualizar testes automatizados relevantes.
- Testes unitários não devem depender de rede, banco ou serviços externos reais.
- Cubra sucesso, falhas, limites, dados ausentes ou vazios e efeitos colaterais relevantes, sem criar testes redundantes ou acoplados a detalhes internos desnecessários.
- Antes de implementar, identifique exemplos de sucesso, recusas e efeitos que não podem ocorrer. Derive as expectativas do requisito revisado, não da implementação ou de testes escritos para ela.
- Separe testes focais de jornadas completas: automatize apenas as pré-condições do teste focal e identifique atalhos e etapas não exercitadas.
- Teste ferramentas de preparação e inspeção, incluindo a ausência de efeitos colaterais quando pré-condições forem inválidas. Scripts auxiliares e testes automatizados não substituem o aceite humano.
- Em ferramentas de teste e preparação, informe explicitamente pré-condições ausentes ou inválidas; não use somente cancelamento silencioso de requisição nem permita efeitos colaterais quando a preparação falhar.
- Execute o menor conjunto de verificações que cubra a mudança e amplie-o quando os resultados justificarem.
- Em mudanças estruturais, execute as verificações arquiteturais disponíveis e os testes dos consumidores afetados.
