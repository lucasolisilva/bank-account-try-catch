# Bank Account System 🏦

Projeto em **Java** focado no estudo de **Tratamento de Exceções Personalizadas** aplicado a um sistema bancário simples.

O objetivo principal é demonstrar como delegar a lógica de validação de negócios para a própria entidade, lançando exceções específicas quando as regras (como limite de saque ou saldo insuficiente) não são atendidas.

## 🛠️ Tecnologias e Conceitos

- **Custom Exceptions**: Uso de `DomainException` para tratar erros de regras bancárias.
- **Try-Catch**: Estrutura para capturar erros de entrada de dados e erros de negócio.
- **Encapsulamento**: Atributos protegidos e métodos que validam o estado do objeto.
- **Lógica de Negócio**: Validações de saque baseadas em saldo e limite pré-definido.



## 🧠 Como Funciona

O usuário cadastra uma conta bancária informando número, titular, saldo inicial e limite de saque. Ao tentar realizar uma operação de retirada, o sistema verifica duas condições: se o valor do saque é maior que o limite permitido para a conta e se há saldo suficiente para completar a transação. Caso alguma dessas regras seja violada, o programa lança uma exceção de domínio com uma mensagem específica, que é capturada e exibida ao usuário no console de forma organizada.