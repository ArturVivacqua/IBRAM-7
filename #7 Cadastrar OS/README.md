# Appium IBRAM - Cadastrar OS

Este documento descreve como instalar do zero as dependencias, configurar o ambiente e executar os testes Appium deste projeto. As versoes seguem as mesmas do codigo:

- Java: 17
- Maven: 3.9.x
- Appium Java Client: 8.6.0
- Selenium: 4.13.0
- JUnit: 4.13.2

## 1) Requisitos de sistema

- Windows 10/11
- Android Studio (para SDK e emuladores)
- Node.js LTS (para Appium)
- Java JDK 17
- Maven 3.9.x
- Dispositivo Android fisico ou emulador

## 2) Instalacao do Java 17

1. Baixe o JDK 17 (Temurin/Adoptium recomendado).
2. Instale normalmente.
3. Configure a variavel de ambiente:

   - JAVA_HOME: caminho do JDK (ex: C:\Program Files\Eclipse Adoptium\jdk-17)
   - PATH: inclua %JAVA_HOME%\bin

4. Validar:

   - `java -version`
   - `javac -version`

## 3) Instalacao do Maven 3.9.x

1. Baixe o Maven 3.9.x em https://maven.apache.org/download.cgi
2. Extraia em uma pasta fixa (ex: C:\Tools\apache-maven-3.9.7)
3. Configure as variaveis:

   - MAVEN_HOME: caminho do Maven
   - PATH: inclua %MAVEN_HOME%\bin

4. Validar:

   - `mvn -version`

## 4) Instalacao do Node.js e Appium

1. Baixe o Node.js LTS em https://nodejs.org
2. Instale normalmente.
3. Validar:

   - `node -v`
   - `npm -v`

4. Instale o Appium globalmente:

   - `npm install -g appium`

5. Validar Appium:

   - `appium -v`

6. Instale o driver UiAutomator2:

   - `appium driver install uiautomator2`

## 5) Android SDK

1. Instale o Android Studio.
2. Abra o Android Studio > SDK Manager e instale:
   - Android SDK Platform (versao do seu dispositivo/emulador)
   - Android SDK Platform-Tools
   - Android SDK Build-Tools
3. Configure as variaveis:

   - ANDROID_HOME: caminho do SDK (ex: C:\Users\<user>\AppData\Local\Android\Sdk)
   - PATH: inclua %ANDROID_HOME%\platform-tools e %ANDROID_HOME%\tools (se existir)

4. Validar com ADB:

   - `adb devices`

## 6) Preparar o dispositivo

1. Dispositivo fisico:
   - Ative o modo desenvolvedor.
   - Ative "Depuracao USB".
   - Conecte via USB e aceite a autorizacao.
2. Emulador:
   - Crie um AVD no Android Studio.
   - Inicie o emulador.

Validar:

- `adb devices` deve listar o device.

## 7) Configuracao do projeto

1. Abra esta pasta no VS Code:

   - `#7 Cadastrar OS`

2. Verifique o `pom.xml` com as versoes:
   - Appium Java Client: 8.6.0
   - Selenium: 4.13.0
   - JUnit: 4.13.2
   - Java: 17

3. Ajuste o arquivo de teste se necessario:

   - Device name e UDID
   - App package e activity

Arquivo principal de teste:

- `src/test/java/tests/CadastrarOsTest.java`

## 7.1) Trechos de codigo que mudam por dispositivo

No arquivo `src/test/java/tests/CadastrarOsTest.java`, ajuste as capacidades abaixo conforme o device/emulador usado:

```java
UiAutomator2Options options = new UiAutomator2Options()
   .setDeviceName("ZF52537HLS")
   .setUdid("ZF52537HLS")
   .setPlatformName("Android")
   .setAutomationName("UiAutomator2")
   .setAppPackage("com.level33.gaviao")
   .setAppActivity("com.level33.gaviao.MainActivity")
   .setNoReset(true)
   .setNewCommandTimeout(Duration.ofSeconds(120));
```

O que ajustar:

- `setDeviceName(...)`: nome do device do `adb devices -l` ou nome do emulador.
- `setUdid(...)`: UDID do device (emulador ou fisico).
- `setAppPackage(...)`: pacote do app instalado no device.
- `setAppActivity(...)`: activity inicial do app.

Dica para descobrir:

- `adb devices -l` mostra o UDID.
- `adb shell dumpsys window | findstr mCurrentFocus` mostra a activity atual.

## 8) Como executar os testes

1. Inicie o servidor Appium:

   - `appium`

2. Em outro terminal, execute:

   - `mvn clean test`

Se tudo estiver correto, o teste abre o app, faz login e entra na tela de Ordem de Servico.

## 9) Validacao dos testes

Sinais de que o teste passou:

- No terminal do Maven, status BUILD SUCCESS.
- O dispositivo executa o fluxo sem travar.
- O Appium nao mostra erros de sessao.

Arquivos de relatorio do Maven:

- `target/surefire-reports/`
  - arquivos `.txt` e `.xml` com o resultado.

## 10) Como identificar bugs

Quando um teste falhar, verifique:

1. **Mensagem de falha do JUnit**
   - Procure por "AssertionError" ou "Elemento nao encontrado".

2. **Log do Appium**
   - Erros de capacidade (capabilities) ou de sessao.
   - Timeouts e falhas no driver.

3. **Estado da tela**
   - O teste falhou porque o app nao estava na tela esperada.
   - Elemento mudou de texto, id ou hierarquia.

4. **Conectividade**
   - Appium nao encontrou o device.
   - ADB offline.

5. **Instabilidade**
   - Ajuste tempos de espera.
   - Use esperas explicitas para elementos criticos.

### Sugestao de triagem rapida

- Reproduza manualmente o fluxo no app.
- Rode o teste novamente para confirmar falha.
- Se falhar sempre, e possivel regressao ou elemento alterado.
- Se falhar as vezes, pode ser problema de sincronizacao.

## 11) Dicas de manutencao

- Padronize IDs e textos no app para facilitar automacao.
- Mantenha as mesmas versoes no `pom.xml`.
- Atualize o README se mudar de device, pacote ou activity.
