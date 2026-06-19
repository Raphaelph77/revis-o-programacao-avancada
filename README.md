# TicketCode - Revisão da Prova

Projeto Java puro, sem Spring Boot, sem banco de dados e sem frameworks externos.

## Padrões implementados

- Builder
- Factory Method
- Strategy
- Adapter
- Decorator
- Observer

## Observação sobre o Builder

Nesta versão, o Builder ficou separado em:

```text
src/main/java/br/com/ticketcode/builder/TicketBuilder.java
```

A classe `Ticket` continua com construtor privado, como pede o enunciado. Para permitir que o builder separado consiga criar o objeto, o `TicketBuilder` chama o método estático:

```java
Ticket.fromBuilder(this)
```

Assim, o construtor permanece privado e a criação continua passando pelo Builder.

## Como compilar e executar pelo terminal

A partir da pasta raiz do projeto:

```bash
javac -encoding UTF-8 -d out $(find src/main/java -name "*.java")
java -cp out br.com.ticketcode.Main
```

No Windows PowerShell, use:

```powershell
Get-ChildItem -Recurse src/main/java -Filter *.java | ForEach-Object { $_.FullName } > sources.txt
javac -encoding UTF-8 -d out @sources.txt
java -cp out br.com.ticketcode.Main
```
