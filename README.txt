LocadoraWeb - Projeto Integrador (Entrega)
========================================

Conteúdo do ZIP:
- Projeto Maven Spring Boot pronto para abrir no NetBeans
- src/main/java/... (controllers, models, services, repositories, main)
- src/main/resources/templates (Thymeleaf templates para as páginas)
- src/main/resources/static (css/style.css, js/scripts.js)
- src/test/java/... (teste unitário CalculoServiceTest)
- locadora_db.sql (script para criar o banco e tabelas)
- README com instruções

Instruções rápidas para rodar (no Windows):
1. Execute o script 'locadora_db.sql' no MySQL Workbench ou terminal para criar o banco.
2. Abra o projeto no NetBeans: File -> Open Project -> selecione a pasta 'LocadoraWebComplete'.
3. Ajuste o arquivo 'src/main/resources/application.properties' com seu usuário/senha do MySQL.
4. No NetBeans: Right click no projeto -> Clean and Build.
5. Run the application (Right click -> Run). Acesse: http://localhost:8080/filmes ou /clientes / emprestimos

Git:
- Inicialize o repositório local e crie um repositório remoto no GitHub, então adicione remote e push.
