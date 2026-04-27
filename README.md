# 🏥 Sistema Inteligente de Previsão UPA

Este projeto foi desenvolvido como parte dos meus estudos em **Análise e Desenvolvimento de Sistemas (UNA)**. O objetivo é fornecer uma estimativa de tempo de espera para pacientes em UPAs, ajudando a reduzir a ansiedade durante a triagem.

## 🚀 Diferenciais do Projeto
- **Lógica de Fila Inteligente:** Caso o usuário não saiba o número exato de pessoas na fila, o sistema utiliza a API `java.time.LocalTime` para gerar uma estimativa automática baseada no horário (picos de movimento vs. horários tranquilos).
- **Tratamento de Exceções:** Implementação de blocos `try-catch` para garantir que o programa não trave caso o usuário digite textos em campos numéricos.
- **Protocolo de Manchester:** Cálculo baseado nas cores padrão de triagem (Laranja, Amarelo, Verde e Azul).

## 🛠️ Tecnologias Utilizadas
- **Linguagem:** Java
- **Conceitos:** Programação Orientada a Objetos (POO), Manipulação de Datas/Horas e Tratamento de Erros.

---
*Projeto desenvolvido com apoio de IA para estruturação de código e aceleração de aprendizado.*
