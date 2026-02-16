# 📧 Email API

API REST para envio de e-mails desenvolvida com Java 17 e Spring Boot.


### 🚀 Tecnologias

Java 17  
Spring Boot  
Maven  

A aplicação estará disponível em:
http://localhost:8080

### 📌 Endpoint
POST /email/enviar

Envia um e-mail com os dados informados no corpo da requisição.

📥 Exemplo de requisição 
```bash
curl --location 'http://localhost:8080/email/enviar' \
--header 'Content-Type: application/json' \
--data-raw '{
    "emailDestinatario":"destinatario@email.com",
    "nomeDestinatario": "destinatario",
    "emailRemetente": "remetente@email.com",
    "assunto":"assunto",
    "conteudo":"Conteúdo do email"
}'
```
✅ Resposta de sucesso
HttpStatus: 204

❌ Exemplo de erro de validação

Caso algum campo esteja inválido, a API retorna HTTP 400 (BAD REQUEST):
```json
{
  "emailRementente: E-mail do remetente inválido, máximo 45 caracteres!",
  "emailRemetente: E-mail inválido"
}
```
