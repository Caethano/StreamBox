# StreamBox – Interface de app de streaming (AD2)

**Disciplina:** STC0328 – Programação para Dispositivos Móveis (IFC Camboriú, 2026/2)
**Aluno:** Caethano Rampelotti da Rosa
**Atividade:** AD2 – Implementação da interface gráfica semelhante à de uma aplicação de escolha

Aplicativo Android nativo, em **Java**, com uma interface inspirada em apps de streaming de vídeo (como a versão antiga do app da Netflix, usada como exemplo no material da Unidade 2).

## Elementos de interface utilizados

| Elemento | Uso na tela |
|---|---|
| `ConstraintLayout` | Container principal que posiciona todos os elementos |
| `MaterialToolbar` | Barra vermelha no topo, com o nome do app |
| `Guideline` | Margens laterais (16dp), centro da tela (50%) e limite da barra inferior |
| `TextView` | Seção "Continuar assistindo", título, episódio, tempos e sinopse |
| `ImageView` | Botões superiores (transmitir e buscar), imagem central, controles e menu inferior |
| `SeekBar` | Barra de progresso do episódio, abaixo da imagem central |
| `View` | Fundo da barra de navegação inferior |

Todas as imagens são **drawables vetoriais** (`res/drawable`), incluindo a ilustração do episódio.

## Funcionalidades

- **Play/Pause:** alterna o ícone e simula a reprodução, avançando a SeekBar 1 segundo por segundo (`Handler`).
- **Voltar/Avançar 10s:** ajusta a posição da SeekBar.
- **SeekBar:** pode ser arrastada e atualiza o tempo atual (`mm:ss`).
- **Toolbar e menu inferior:** mostram um `Toast` ao clicar.
- A reprodução pausa quando o app vai para segundo plano (`onPause`).

## Como executar

1. Abra a pasta do projeto no **Android Studio** (File › Open).
2. Aguarde a sincronização do Gradle.
3. Conecte o celular com depuração USB (pode espelhar com o **scrcpy**) ou use um emulador.
4. Clique em **Run ▶**.

Requisitos: Android 7.0 (API 24) ou superior.

## Estrutura

```
app/src/main/
├── java/com/caethano/streambox/MainActivity.java
├── res/layout/activity_main.xml
├── res/drawable/   (ícones e ilustração vetoriais)
└── res/values/     (cores, textos e tema)
```
