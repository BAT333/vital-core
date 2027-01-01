# Vital-Core

Vital-Core é um projeto de estudo em Java 25 e Spring Boot 4.2.0 para triagem preventiva de saúde e avaliação de risco de sinais vitais. O projeto também serve como estudo de IA implementada do zero em Java puro.

## Aviso importante

Vital-Core é uma simulação educativa de monitoramento preventivo. Não é um sistema de diagnóstico clínico e não substitui avaliação médica profissional.

## Estado atual

Implementado:

- Aplicação Spring Boot com Java 25.
- Entidades de domínio `Patient`, `Doctor` e `VitalSigns`.
- Classe de domínio `Consultation`, com fluxo completo de aplicação, persistência JPA e API REST.
- Ports de domínio `PatientRepository`, `DoctorRepository` e `VitalSignsRepository`.
- Adaptadores Spring Data JPA para pacientes, médicos e sinais vitais.
- Banco H2 em memória configurado pela aplicação.
- Services de aplicação `PatientService`, `DoctorService` e `VitalSignsService`.
- Controllers REST de pacientes, médicos e sinais vitais.
- Metadados OpenAPI gerados com Springdoc.
- Testes de aplicação, domínio, infraestrutura web e repositórios JPA/H2.

Planejado:

- Modelos de IA.
- Configuração de segurança.
- Avaliação clínica por modelos de IA.

## Requisitos

- JDK 25.
- Permissões de execução para `./mvnw` em sistemas Unix.
- Conexão com o Maven Central na primeira execução, caso as dependências ainda não estejam disponíveis localmente.

Versões declaradas em `pom.xml`:

- Java: 25.
- Spring Boot: 4.2.0.

## Executar

Na raiz do projeto:

```bash
./mvnw spring-boot:run
```

O Spring Boot inicia a aplicação pela classe `VitalCoreApplication`.

Com a configuração padrão, a aplicação usa H2 em memória:

```text
URL: jdbc:h2:mem:vital-core
Usuário: sa
Senha: vazia
```

Os dados não são duráveis: reiniciar ou encerrar o banco/aplicação pode limpar os registros.

## APIs locais

Com o servidor iniciado na porta padrão (`8080`), os controllers expõem:

- Pacientes: `http://localhost:8080/api/patients`
- Médicos: `http://localhost:8080/api/doctors`
- Sinais vitais: `http://localhost:8080/api/vital-signs`

As rotas convencionais fornecidas pelo Springdoc são a interface Swagger em
`http://localhost:8080/swagger-ui.html` e o documento OpenAPI em
`http://localhost:8080/v3/api-docs`. Nesta revisão, a disponibilidade dessas
rotas foi validada em runtime: `/v3/api-docs` respondeu HTTP 200 e a Swagger
UI esteve disponível.

O H2 console está habilitado em `http://localhost:8080/h2-console`.

## Testar

Execute toda a suíte:

```bash
./mvnw test
```

Execute testes JPA de um domínio:

```bash
./mvnw -Dtest=JpaPatientRepositoryTests test
./mvnw -Dtest=JpaDoctorRepositoryTests test
./mvnw -Dtest=JpaVitalSignsRepositoryTests test
```

## Persistência

O projeto usa `spring-boot-starter-data-jpa` e H2. As entidades JPA ficam em `com.vitalcore.infrastructure.persistence.model`; os adaptadores em `com.vitalcore.infrastructure.persistence.repository`.

Principais propriedades em `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:h2:mem:vital-core;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.open-in-view=false
```

## Organização

```text
com.vitalcore/
  domain/
  application/
  ai/
  infrastructure/
    web/
    persistence/
      model/
      repository/
    security/
    config/
  vital_core/
```

As dependências apontam para dentro: infraestrutura depende de application e domain; application depende de abstrações do domain. Domain e application não dependem de JPA/Spring Data.

`com.vitalcore.ai` e `com.vitalcore.infrastructure.security` permanecem
planejados. Não são implementados neste momento.

## Documentação

- [Mapa de contexto](docs/CONTEXT-MAP.md)
- [Arquitetura](docs/ARCHITECTURE.md)
- [Visão do produto](docs/PRODUCT.md)
- [Persistência JPA/H2](docs/vital-core/persistence-docs.md)
- [ADR JPA/H2](docs/vital-core/adr/001-jpa-h2-persistence.md)
- [API de médicos](docs/vital-core/doctor/doctor-docs.md)
- [API de pacientes](docs/vital-core/patient/patient-docs.md)
- [Repository de pacientes](docs/vital-core/patient/repository-docs.md)
- [Service de pacientes](docs/vital-core/patient/service-docs.md)
- [API de sinais vitais](docs/vital-core/vital-signs/vital-signs-docs.md)
- [API e fluxo de consultas](docs/vital-core/consultation/consultation-docs.md)
