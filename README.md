🚀 Spring Boot Expert API: High-Performance Product Management
Esta API de gerenciamento de produtos foi desenvolvida como parte de um aprimoramento técnico avançado em Spring Boot 3 e Java 17+. O projeto demonstra a aplicação de padrões corporativos para a construção de serviços robustos, escaláveis e prontos para integração.  

🛠️ Stack Técnica
• Linguagem: Java 17 (LTS)

• Framework: Spring Boot 3

• Persistência: Spring Data JPA / Hibernate  

• Database: H2 Database (In-Memory para Desenvolvimento/Testes)  

• Configuração: YAML (melhor legibilidade e suporte a perfis)  

• Testes de Integração: Postman

🏗️ Padrões de Projeto & Decisões de Engenharia
1. Arquitetura em Camadas (MVC)
A aplicação segue uma separação rigorosa de responsabilidades para facilitar a manutenção e testes:

• Controller Layer: Gerenciamento de endpoints REST e tratamento de Path Variables e Request Params.  

• Repository Layer: Interfaceamento com o banco de dados via JpaRepository, otimizando consultas através de Query Methods como o findByNome.  

• Model Layer: Entidades mapeadas com Jakarta Persistence, garantindo conformidade com os padrões Java atuais.  

2. Identificação Distribuída (UUID)
Em vez de IDs sequenciais, a API utiliza UUID (Universal Unique ID) para a identificação dos recursos. Essa escolha técnica previne ataques de enumeração e garante a unicidade do ID em sistemas distribuídos.  

3. Persistência e Inicialização Automática
Utilização do arquivo data.sql para garantir a consistência do esquema de banco de dados e a disponibilidade imediata da tabela produto durante o ciclo de inicialização do Spring.

📋 Especificação Técnica da API
Verbo	         Endpoint	                           Funcionalidade
POST	        /produtos	               Persistência de novo recurso com geração de UUID.  

GET	          /produtos/{id}	         Recuperação de recurso por identificador único.  

GET	         /produtos?nome=...	      Query Parameter Search para filtragem de produtos.  

PUT	         /produtos/{id}	         Atualização integral de recurso via ID.  

DELETE	     /produtos/{id}	         Remoção física do recurso na base de dados.

⚙️ Configurações de Ambiente
A API utiliza o arquivo application.yml para centralizar as propriedades de configuração, incluindo o console do H2 para auditoria de dados em tempo real durante o desenvolvimento:  

Caminho do Console: /h2-console

JDBC URL: jdbc:h2:mem:produtos

🚀 Como Executar
Clone este repositório:
git clone https://github.com/raimundo412/Spring-Boot-Project-I.git

Build e Execução via Maven:
./mvnw spring-boot:run

Desenvolvido por Raimundo Barbosa da Silva
Desenvolvedor de Software com foco em Engenharia de Dados e Backend.

