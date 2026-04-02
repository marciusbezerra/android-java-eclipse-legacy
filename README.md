# android-java-eclipse-legacy

![Acervo legado Android em Eclipse](readme.png)

Este repositório reúne um conjunto de projetos antigos em `Android + Java + Eclipse/ADT`, preservados como acervo técnico. A ideia aqui não é vender modernidade: é documentar código legado simples, direto e representativo de uma fase em que muita coisa ainda era novidade no ecossistema Android.

Todos os diretórios deste repositório têm em comum o uso do `Eclipse` como ambiente de desenvolvimento. Alguns são aplicativos completos, outros são bibliotecas/utilitários de apoio que faziam parte do mesmo fluxo de trabalho legado.

## Higienização antes de publicação

Antes de preparar este README, foi feita uma revisão básica de informações sensíveis para evitar expor dados indevidos em repositório público.

- Credenciais reais hardcoded encontradas em `MCBServiceApplication` foram substituídas por placeholders públicos.
- Endereços de e-mail pessoais expostos em telas “Sobre/Créditos” também foram removidos.
- Permanecem alguns endpoints, IPs locais e integrações antigas apenas como vestígio histórico do funcionamento original dos apps.

## Índice rápido

- `appcompat_v7`
- `AutoCompleteAndCustomizedToast`
- `CicloVida`
- `FileExplorer`
- `Foto e Video do SD`
- `google-play-services_lib`
- `MCB Pratice in Fragment`
- `MCB Sms`
- `MCB Utils`
- `MCB Video Search`
- `MCBServiceApplication`
- `MovieCollection`
- `PushNotifications`
- `Task Counter`
- `TestScroll`
- `TestWidgets`
- `VeicaMobile`

## Projetos

### appcompat_v7
**Ano de referência:** `2013`  
Biblioteca legada de compatibilidade da época do `ActionBar`/tema Holo, usada para levar componentes mais novos a versões antigas do Android. Não é um app final, mas faz parte do contexto real de desenvolvimento em `Eclipse + ADT`.

### AutoCompleteAndCustomizedToast
**Ano de referência:** `2015`  
Exemplo simples focado em `AutoCompleteTextView` e `Toast` customizado. Mostra uma abordagem bem direta de interface Android clássica: `Activity` única, adapter manual e interação toda concentrada em uma tela.

### CicloVida
**Ano de referência:** `2012`  
Projeto didático para demonstrar o ciclo de vida de uma `Activity`, exibindo eventos como `onCreate`, `onStart`, `onResume`, `onPause`, `onStop` e `onRestart` com `Toast`. É o tipo de app-base usado para entender o comportamento do Android na prática.

### FileExplorer
**Ano de referência:** `2013`  
Utilitário de navegação em arquivos e diretórios, com seleção de caminho, criação de pasta/arquivo e retorno de resultado por `Intent`. Funciona como componente reaproveitável, não apenas como app isolado.

### Foto e Video do SD
**Ano de referência:** `2013`  
Exemplo voltado a captura de foto e vídeo com `MediaStore`, gravando saída no armazenamento externo (`SD`). Representa bem a fase em que manipular câmera e diretório físico do aparelho ainda era tratado de forma bastante manual.

### google-play-services_lib
**Ano de referência:** `2013`  
Importação legada do `Google Play Services` no formato clássico do `Eclipse`. Era comum manter essa biblioteca dentro do workspace para habilitar recursos como push, APIs Google e serviços móveis antes da era Gradle.

### MCB Pratice in Fragment
**Ano de referência:** `2013`  
Coletânea de experimentos com `Fragments`, navegação em duas telas, `Bluetooth`, RSS, XML e geração de planilha. Apesar do nome informal, é um projeto bem característico da época em que `FragmentActivity` virou peça central na organização de interfaces Android mais elaboradas.

### MCB Sms
**Ano de referência:** `2013`  
Projeto voltado a recebimento e organização de SMS, com `BroadcastReceiver`, notificações e persistência local. O conjunto de classes sugere uma tentativa de tratar mensagens, clientes e histórico de forma mais estruturada do que os exemplos básicos comuns da época.

### MCB Utils
**Ano de referência:** `2011`  
Biblioteca utilitária própria, usada como apoio por outros projetos deste acervo. O indício mais antigo encontrado está nos assets do projeto, o que combina com a ideia de uma base reaproveitada e levada adiante em apps posteriores.

### MCB Video Search
**Ano de referência:** `2013`  
Aplicação de busca de vídeos com `SearchView`, listagem e integração com serviço remoto. Para um projeto simples, já traz uma proposta interessante para a época: pesquisa, adapter próprio, objetos de domínio e consumo de dados externos.

### MCBServiceApplication
**Ano de referência:** `2013`  
Projeto experimental mais sensível do acervo, combinando `BroadcastReceiver`, `AccessibilityService`, `NotificationListenerService`, armazenamento local e envio de informações por e-mail. É um exemplo bem típico de exploração de serviços em segundo plano e eventos do sistema em Android clássico.

### MovieCollection
**Ano de referência:** `2013`  
Protótipo enxuto para coleção de filmes, com layout baseado em `GridView`. Está num estágio simples, mas já indica a intenção de catalogar itens visuais em formato de grade, algo muito comum em apps multimídia da época.

### PushNotifications
**Ano de referência:** `2013`  
Exemplo legado de push usando `Google Cloud Messaging (GCM)`, antes do `Firebase Cloud Messaging`. Faz registro do dispositivo, guarda o `registration id`, conversa com backend HTTP e trata recebimento de notificação, o que era relativamente avançado para projetos pequenos daquele período.

### Task Counter
**Ano de referência:** `2013`  
Gerenciador de tarefas com estados, cadastro, edição e persistência local. O projeto inclui até arquivos de design e uma lista de TODOs bem reveladora do processo de desenvolvimento, mostrando uma tentativa de transformar uma ideia simples em ferramenta de uso prático.

### TestScroll
**Ano de referência:** `2013`  
Protótipo mínimo de interface para testar comportamento de rolagem e ocupação vertical de tela com vários campos. É um projeto de laboratório, útil mais pelo contexto de experimentação do que por regra de negócio.

### TestWidgets
**Ano de referência:** `2013`  
Coleção de exemplos de widgets e telas de estudo: soma, compras, cálculo, lista telefônica, galeria, `DatePicker`, `TimePicker`, menus, listas com imagens e atualização de interface. É praticamente um caderno de exercícios Android em formato de app.

### VeicaMobile
**Ano de referência:** `2011`  
Projeto corporativo/mobile mais antigo do conjunto, com indícios explícitos de `2011` em metadados do próprio projeto e assets. Trabalha com login, paginação, busca, tabs e consumo de `WebService SOAP`, voltado a operação de tráfego/escala urbana, o que o torna um dos itens mais representativos do acervo legado.

## Observação final

Este repositório foi mantido com cara de acervo histórico de `Android legado em Eclipse`, e não como base pronta para manutenção moderna. Se algum projeto voltar a ser reaproveitado no futuro, o caminho natural seria migrar gradualmente para `Android Studio`, `Gradle` e APIs atuais.
