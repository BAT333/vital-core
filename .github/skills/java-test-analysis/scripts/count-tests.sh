#!/usr/bin/env bash

set -euo pipefail

target_dir="${1:-src/test}"

echo "Inicio do teste"

if [ ! -d "$target_dir" ]; then
  echo "Aviso: diretorio '$target_dir' nao encontrado." >&2
  echo "Teste finalizou"
  exit 1
fi

count="$(
  find "$target_dir" -type f \
    \( -name "*Test.java" -o -name "*Tests.java" \) \
    | wc -l \
    | tr -d '[:space:]'
)"

echo "Arquivos de teste encontrados em $target_dir: $count"
echo "Teste finalizou"
