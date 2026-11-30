# 🎓 Gerenciador de Alunos — Java Swing & MVC

![Java](https://img.shields.io/badge/Java-7C3AED?style=for-the-badge)
![Swing GUI](https://img.shields.io/badge/Java_Swing-4F46E5?style=for-the-badge)
![Arquitetura MVC](https://img.shields.io/badge/Arquitetura_MVC-2563EB?style=for-the-badge)

Aplicação desktop com interface gráfica desenvolvida em **Java (Swing)** durante a disciplina de **Linguagem de Programação II (LP2)** no **CEFET-MG**, aplicando na prática o padrão de **Arquitetura MVC (Model-View-Controller)**.

---

## ✨ Funcionalidades

- **Cadastro de Alunos**: inserção de matrícula e nome com validação contra matrículas duplicadas ou inválidas;
- **Listagem Dinâmica**: renderização de componentes visuais (`AlunoComponent`) para cada registro cadastrado;
- **Edição em Tempo Real**: habilitação dos campos diretamente na linha do aluno para atualizar matrícula e nome;
- **Remoção de Registros**: exclusão individual com atualização imediata da interface gráfica.

---

## 🗂️ Estrutura em Camadas (MVC)

```text
src/
├── model/
│   └── Aluno.java            # Entidade Aluno e gerenciamento da lista em memória
├── view/
│   ├── JanelaPrincipal.java  # Janela principal (JFrame), formulário e painel de listagem
│   └── AlunoComponent.java   # Componente customizado (JPanel) para cada item da lista
├── controller/
│   └── AlunoController.java  # Eventos dos botões, validações e sincronização Model <-> View
└── TesteMVC.java             # Ponto de entrada (main) que instancia e conecta as camadas
```

---

## 🚀 Como Compilar e Executar

Com o **JDK** instalado:

```bash
cd src
javac TesteMVC.java model/*.java view/*.java controller/*.java
java TesteMVC
```

---

Desenvolvido nos estudos de LP2 — **[Miguel Silva (@Miguelsrs13)](https://github.com/Miguelsrs13)** 💜
