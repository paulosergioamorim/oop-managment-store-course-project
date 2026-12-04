# Sistema de agendamento de serviços domésticos

Trabalho de Programação Orientada a Objetos (UFES). Aplicação de terminal em Java para agendar serviços domésticos entre clientes e profissionais.

## Requisitos

- JDK 19 ou superior (o projeto usa `Locale.of`)
- `make`

## Compilação e execução

```bash
make build
make run
make clean
```

Execute em um terminal interativo. Os dados ficam apenas em memória e são perdidos ao encerrar.

## Usuários de exemplo

| Perfil | E-mail | Senha |
|---|---|---|
| Administrador | `admin@gmail.com` | `admin` |
| Cliente | `clara@gmail.com` | `clara` |
| Cliente | `roberto@gmail.com` | `roberto` |
| Profissional | `mario@gmail.com` | `mario` |
| Profissional | `maria.limpeza@gmail.com` | `maria` |
| Profissional | `jorge@gmail.com` | `jorge` |

No cadastro, o e-mail deve ser `@gmail.com` e o CPF deve seguir o formato `111.222.333-44`.

## Funcionalidades

| Perfil | Ações |
|---|---|
| Visitante | Login e cadastro como cliente ou profissional |
| Cliente | Listar, solicitar, cancelar e finalizar agendamentos; realizar pagamentos |
| Profissional | Gerenciar disponibilidades, serviços e política de cancelamento; confirmar ou rejeitar agendamentos |
| Administrador | Gerenciar serviços, recursos, estoques e políticas de cancelamento |

## Regras de negócio

- O agendamento deve caber em uma faixa de disponibilidade do profissional.
- Conflitos de horário são recusados. Um agendamento urgente cancela, sem multa, os não urgentes conflitantes ainda ativos; dois urgentes não podem se sobrepor.
- Agendamentos urgentes custam 50% a mais.
- A confirmação consome os recursos do serviço; a finalização devolve ao estoque os não consumíveis.
- O cancelamento de um agendamento confirmado, dentro do prazo definido na política do profissional, gera multa ao cliente.
- A finalização acrescenta o preço do serviço à conta do cliente.

## Estrutura

| Diretório (`src/`) | Conteúdo |
|---|---|
| `models/` | Entidades do domínio |
| `services/` | Armazenamento em memória, autenticação e regras sobre as coleções |
| `menus/` | Interface de terminal |
| `exceptions/` | `DomainException` |
| `Main.java` | Montagem das dependências, dados de exemplo e laço principal |
