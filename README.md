# **Projeto de Programação Orientada a Objetos (POO)**

Este repositório contém a implementação completa da atividade final solicitada na disciplina de Programação Orientada a Objetos, baseada no PDF.  
O sistema simula parte da estrutura de uma universidade por meio de classes, herança, composição e polimorfismo.

---

# **Objetivo do Projeto**
O objetivo é aplicar os principais conceitos de POO em Java:

- Classes e Objetos  
- Encapsulamento  
- Construtores  
- Herança  
- Polimorfismo  
- Sobrescrita de métodos  
- Composição (classe Turma)  
- Uso de ArrayList  

---

# **Estrutura das Classes (Resumo)**

## **Classe Pessoa (abstrata)**
Representa um ser humano dentro do sistema.

**Atributos:**
- nome  
- idade  
- cpf  

**Métodos:**
- getters e setters  
- `fazerAniversario()` — incrementa a idade  

É a **classe pai** de Visitante, Aluno e Professor.

---

## **Classe Disciplina**
Representa uma disciplina da universidade.

**Atributos:**
- código  
- semestre  
- nome  

Contém apenas construtor, getters e setters.

---

## **Classe Aluno (herda Pessoa)**
Representa um aluno da instituição.

**Atributos:**
- matrícula  

**Métodos:**
- `pagarMensalidade()` — genérico  

É a **classe pai** de Regular e Bolsista.

---

## **Classe Regular (herda Aluno)**
Aluno que paga mensalidade integral.

**Sobrescreve:**
- `pagarMensalidade()`  

---

## **Classe Bolsista (herda Aluno)**
Aluno beneficiado com bolsa.

**Sobrescreve:**
- `pagarMensalidade()` — com desconto ou isenção  

---

## **Classe Professor (herda Pessoa)**
Representa o professor responsável pelas turmas.

**Atributos:**
- centro (unidade de ensino)

**Método:**
- `darAula()`  

---

## **Classe Visitante (herda Pessoa)**
Representa uma pessoa que não está matriculada ou vinculada.  
Não possui métodos avançados — serve apenas para demonstrar herança.

---

## **Classe Turma**
Mostra a composição entre objetos.

**Atributos:**
- código da turma  
- disciplina  
- professor  
- lista de alunos (`List<Aluno>`)  

**Métodos:**
- `adicionarAluno()`  
- `removerAluno()`  
- `listarAlunos()`  

Cada turma contém:
- 1 disciplina  
- 1 professor  
- vários alunos  

---

# **Main — Execução do Sistema**

No método `main`, o programa realiza:

### ✔ Criação das disciplinas  
### ✔ Criação de 3 alunos (2 regulares e 1 bolsista)  
### ✔ Criação do professor  
### ✔ Criação de 2 visitantes  
### ✔ Criação de 3 turmas  
Cada turma recebe:
- disciplina  
- professor  
- todos os alunos  

### ✔ Impressão das informações de cada turma  
Mostrando:
- código  
- professor  
- disciplina  
- lista de alunos matriculados  

---

# **Conceitos de POO Aplicados**

✔ **Abstração** → Classe Pessoa  
✔ **Encapsulamento** → getters/setters  
✔ **Herança** → Visitante, Aluno, Professor  
✔ **Polimorfismo** → pagarMensalidade()  
✔ **Sobrescrita de métodos** → Regular e Bolsista  
✔ **Composição** → Turma contém Professor, Disciplina e Alunos  
✔ **List** → Lista de alunos nas turmas  

---