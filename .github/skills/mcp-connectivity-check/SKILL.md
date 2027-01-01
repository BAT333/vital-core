---
name: mcp-connectivity-check
description: Verifica, testa e diagnostica a integração entre o GitHub Copilot e servidores MCP configurados no workspace, especialmente o servidor mcp-java-puro desenvolvido com MCP Java SDK. Utilize quando precisar validar a disponibilidade das ferramentas echo e clima (ou Clima), testar suas execuções ou identificar problemas de conexão.
---

# MCP Connectivity Check

## 1. Objetivo

Verificar se o GitHub Copilot consegue acessar e executar as ferramentas disponibilizadas por servidores MCP conectados ao workspace.

O foco inicial é validar a integração com o servidor:

`mcp-java-puro`

As ferramentas utilizadas como teste de conectividade e resposta serão:

`echo`

`clima` (ou `Clima`, conforme o nome registrado no servidor)

A validação deve utilizar exclusivamente as ferramentas MCP disponibilizadas na sessão atual do Copilot.

## 2. Arquitetura da integração

A arquitetura esperada é:

```text
GitHub Copilot
      |
      v
MCP Client do VS Code
      |
      | STDIO
      v
mcp-java-puro
      |
      v
MCP Java SDK
      |
      +---> Tool: echo  ---> CallHandler ---> CallToolResult
      |
      +---> Tool: clima ---> CallHandler ---> CallToolResult
