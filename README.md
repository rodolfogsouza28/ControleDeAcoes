# Controle de Ações

## Descrição
Sistema desenvolvido em Java para gerenciamento de ações, compras e vendas, utilizando banco de dados MySQL.

## Tecnologias utilizadas
- Java 21
- Maven
- MySQL
- JDBC
- NetBeans 22

## Arquitetura do projeto

O projeto foi organizado em camadas para separar responsabilidades e facilitar a manutenção e evolução do sistema.

| Pacote | Responsabilidade |
|---|---|
| config | Configurações do banco e criação dos serviços |
| model | Representação das entidades do sistema |
| repository | Contratos de acesso aos dados |
| dao | Implementação das operações no banco |
| service | Regras de negócio e validações |
| teste | Testes manuais dos serviços |

## Princípios aplicados

- **SRP:** separação das responsabilidades entre as camadas.
- **DIP:** os serviços dependem de interfaces de repositório.
- **Injeção de dependência:** utilização de construtores para fornecer as dependências.
- **DAO:** encapsulamento das operações de persistência.
- **Service Layer:** centralização das regras de negócio.

## Configuração do banco de dados

O sistema utiliza um banco de dados MySQL chamado `bolsadevalores`.

Configure as seguintes variáveis de ambiente:

- `DB_USER`: usuário do banco.
- `DB_PASSWORD`: senha do banco.

## Compilação

O projeto utiliza Maven. Para compilar, execute:

```bash
mvn clean install
```

## Objetivo da refatoração

Melhorar a organização do código, reduzir o acoplamento entre as camadas, centralizar as regras de negócio e preparar a estrutura para futuras evoluções, incluindo uma possível aplicação web.
