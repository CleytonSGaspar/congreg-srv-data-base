# Projeto CongregSrvDataBase

Este é um projeto Spring Boot que implementa um serviço de banco de dados para reuniões. Ele utiliza o Spring Data JDBC para interagir com o banco de dados e possui as seguintes funcionalidades:

- Autocarga de dependências do Maven.
- Configuração do Spring Boot Actuator para monitoramento e administração da aplicação.
- Serviço de reuniões com recursos de criação, leitura, atualização e exclusão de reuniões.
- Serviço de usuário com recursos de autenticação e autorização.
- Integração com o Google Calendar para agendamento de reuniões.
- Uso do Spring Security para autenticação e autorização.
- Uso do Spring Data JDBC para persistência de dados.
- Uso do Spring Web para criação de endpoints RESTful.

## Pré-requisitos

Certifique-se de ter o seguinte software instalado:

- Java 11
- Maven

## Configuração

1. Clone o repositório:

2. Navegue até o diretório do projeto:

3. Execute o seguinte comando para compilar e executar o projeto:
mvn spring-boot:run

## Uso

Para usar o serviço, você pode fazer chamadas HTTP para os seguintes endpoints:

- `/meetings`: para criar, ler, atualizar e excluir reuniões.
- `/users`: para autenticar e autorizar usuários.

## Contribuição

Se você quiser contribuir para este projeto, siga estas etapas:

1. Faça um fork do repositório.
2. Crie uma nova branch: `git checkout -b feature/nome-da-sua-features`.
3. Faça as suas alterações e faça o commit: `git commit -m 'Adicione sua nova feature'`.
4. Faça o push para a nova branch: `git push origin feature/nome-da-sua-features`.
5. Envie um pull request.
