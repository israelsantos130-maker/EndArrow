# Flecha do Ender (Minecraft 26.4, Fabric)

Receita: 2 Pérolas do Ender (em qualquer posição) = 1 Flecha do Ender.
Funciona em arco e besta. Ao acertar um bloco ou criatura, você é teleportado. Sem dano de teleporte.

## Gerar o .jar pelo site do GitHub
1. Crie um repositório novo em github.com (botão "+" > New repository).
2. Clique em "uploading an existing file" e arraste TUDO de dentro da pasta flecha-do-ender.
3. Abra a aba Actions. Se não aparecer nenhuma execução, a pasta .github não subiu:
   use Add file > Create new file, digite o nome `.github/workflows/build.yml` e cole o conteúdo desse arquivo.
4. Quando aparecer o visto verde, abra a execução e baixe "mod" em Artifacts.
5. Descompacte e copie o flecha-do-ender-1.0.0.jar para a pasta mods.

## No computador (com Java 25)
`gradlew.bat build` (Windows) ou `./gradlew build`. O .jar fica em build/libs.

Para jogar: Fabric Loader 0.20.1 ou mais novo e Fabric API na pasta mods.

## Licença
CC0 1.0 (domínio público): copie, modifique, redistribua ou venda, sem pedir permissão nem dar crédito.
