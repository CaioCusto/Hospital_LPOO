# 🏥 Sistema de Gestão Hospitalar

Sistema de gestão hospitalar desenvolvido em **Java** como projeto acadêmico da disciplina de Linguagem de Programação Orientada a Objetos (LPOO).

O projeto simula o gerenciamento de atendimentos hospitalares, permitindo organizar pacientes de acordo com seus níveis de urgência, controlar atendimentos médicos e consultar informações dos pacientes.

## 🚀 Funcionalidades

- **Gerenciamento de pacientes:** cadastro e consulta de informações dos pacientes.
- **Gerenciamento de profissionais:** representação de médicos, recepcionistas e gerentes.
- **Triagem:** registro de sintomas, pressão arterial, temperatura e oxigenação.
- **Classificação de urgência:** classificação dos pacientes em cinco níveis de prioridade.
- **Fila de prioridade:** organização automática dos atendimentos conforme o nível de urgência.
- **Controle de atendimentos:** chamada do próximo paciente, atribuição de médicos e conclusão dos atendimentos.
- **Controle de acesso:** validação de chave de autorização para chamar pacientes.
- **Relatórios:** geração de relatórios e armazenamento do histórico de atendimentos em arquivo de texto.

## 🛠️ Tecnologias e conceitos utilizados

- Java
- Programação Orientada a Objetos (POO)
- Encapsulamento
- Herança
- Polimorfismo
- Estrutura de dados: Lista Encadeada
- Fila de Prioridade
- Enumerações (Enum)
- Tratamento de Exceções
- Manipulação de arquivos

## 📚 Estrutura do projeto

O projeto está organizado em classes com responsabilidades específicas:

| Classe | Responsabilidade |
|---|---|
| `Main` | Inicialização e execução do sistema |
| `Paciente` | Representação dos pacientes |
| `Medico` | Representação dos médicos |
| `Funcionario` | Classe base dos funcionários |
| `Atendimento` | Controle das informações dos atendimentos |
| `Triagem` | Armazenamento dos dados da triagem |
| `NivelUrgencia` | Definição dos níveis de prioridade |
| `FilaDePrioridade` | Organização da fila de pacientes |
| `HospitalControlador` | Controle da entrada e chamada de pacientes |
| `GeradorRelatorios` | Geração de relatórios de atendimento |
| `GeradorArquivos` | Armazenamento de relatórios em arquivos |

## ▶️ Como executar

**Pré-requisitos:**
- Java JDK instalado.
- Terminal ou IDE de sua preferência.

**1. Clone o repositório:**

```bash
git clone (https://github.com/CaioCusto/Hospital_LPOO.git)
```

**2. Entre na pasta do projeto:**

```bash
cd Hospital_LPOO
```

**3. Compile os arquivos:**

```bash
javac *.java
```

**4. Execute o sistema:**

```bash
java Main
```

## 💻 Menu do sistema

O sistema disponibiliza as seguintes opções:

1. Exibir pacientes.
2. Exibir médicos.
3. Exibir funcionários.
4. Exibir fila de prioridade.
5. Chamar próximo paciente.
6. Concluir atendimento.
7. Exibir dados de um paciente.
0. Sair.

## 🎯 Objetivo acadêmico

O projeto tem como objetivo aplicar conceitos de Programação Orientada a Objetos e estruturas de dados na construção de uma aplicação prática, simulando processos de organização e gerenciamento de atendimentos hospitalares.

---

**Projeto acadêmico — Licenciatura em Computação | IFBA**
