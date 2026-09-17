package Exercício.treino_seção_17;

import Exercício_de_POO.contaCorrente;
import Livro.Livro;

/** > Exercício 1: Criando uma Classe Celular

    Crie uma classe Celular que tenha as seguintes propriedades: marca, modelo, bateria. 
    Implemente os métodos para ligar e desligar o celular, 
    e outro método que simule o consumo da bateria quando o celular é usado. 
    Crie a classe principal para instanciar dois objetos Celular 
    e testar os métodos criados.

    > Exercício 2: Classe Aluno com Encapsulamento e Construtores

    Crie uma classe Aluno com as propriedades privadas nome, matricula, notaFinal. 
    Adicione um construtor parametrizado para inicializar essas propriedades e 
    implemente os setters e getters com validação para garantir
    que o nome não esteja vazio e a nota final esteja entre 0 e 100. 
    Na classe principal, crie dois objetos da classe Aluno, 
    atribua valores e exiba as informações.

    > Exercício 3: Classe ContaCorrente com Métodos e Encapsulamento

    Implemente uma classe ContaCorrente com as propriedades privadas titular, saldo e limiteSaque. 
    Crie os métodos para depositar(), sacar() e exibirSaldo(). 
    O método de saque deve verificar se o valor é menor ou igual ao limite de saque 
    e se o saldo é suficiente. 
    Crie dois objetos da classe ContaCorrente e teste os métodos criados.

    > Exercício 4: Classe ProdutoEletronico com Método dentro de Método

    Crie uma classe ProdutoEletronico com as propriedades nome, preco, e garantia. 
    Implemente um método para aplicar desconto no preço e, dentro desse método, 
    chame outro método que calcula o valor do desconto. 
    Crie um objeto da classe ProdutoEletronico, aplique o desconto 
    e exiba as informações após a alteração do preço.

    > Exercício 5: Classe LivroBiblioteca com Lógica em Setters e Getters

    Crie uma classe LivroBiblioteca com as propriedades privadas titulo, autor, e disponivel (boolean). 
    Adicione métodos para pegar emprestado (definindo disponivel como false) 
    e devolver o livro (definindo disponivel como true). 
    Nos setters e getters, adicione a lógica para verificar se o livro está disponível 
    ou já emprestado antes de permitir a ação. 
    Na classe principal, instancie dois livros e simule o processo de empréstimo e devolução. */

public class POO {
    public static void main(String[] args) {
        //1- Ex
        Celular Iphone = new Celular();

        Iphone.marca = "Apple";
        Iphone.modelo = "Iphone10";
        Iphone.bateria = 100;

        Iphone.exibriInfo();
        Iphone.ligarCelular();
        Iphone.desligarCelular();
        Iphone.ligarCelular();
        Iphone.gastarBeteria(30);

        System.out.println("------------------------------------------------");

        //2- Ex
        Aluno aluno1 = new Aluno("Edgar", "123", 10);

        System.out.println(aluno1.getNome());
        System.out.println(aluno1.getNotaFinal());

        aluno1.setNome("José Edgar");
        aluno1.setNotaFinal(110);

        System.out.println(aluno1.getExibirInfo());

        Aluno aluno2 = new Aluno("João", "145", 20);

        System.out.println(aluno2.getNome());
        System.out.println(aluno2.getNotaFinal());

        aluno2.setNome("João Flipe");
        aluno2.setNotaFinal(60);

        System.out.println(aluno2.getExibirInfo());

        System.out.println("---------------------------------------------------");

        //3- Ex
        ContaCorrente conta1 = new ContaCorrente("Edgar", 100, 50);

        System.out.println(conta1.getExibirInfo());
        conta1.exibirSaldo();

        conta1.depositar(500);

        conta1.sacar(60);

        System.out.println(conta1.getExibirInfo());

        ContaCorrente conta2 = new ContaCorrente("José", 1000, 700);

        System.out.println(conta2.getExibirInfo());
        conta2.exibirSaldo();

        conta2.depositar(600);

        conta2.sacar(300);

        System.out.println(conta2.getExibirInfo());

        System.out.println("-----------------------------------------------");

        //4- Ex
        ProdutoEletronico celular = new ProdutoEletronico("Galaxy", 1000, 10);

        System.out.println(celular.getExibirInfo());

        celular.aplicarDesconto(10);
        
        System.out.println("------------------------------------------------");

        //5- Ex
        LivroBiblioteca java = new LivroBiblioteca("Paul Deitel", "Java como programar", false);

        System.out.println(java.getExibirInfo());

        java.pegarEmprestado();

        java.devolverLivro();

        java.pegarEmprestado();

        LivroBiblioteca sistemas_operacionais = new LivroBiblioteca("Tanenbaum", "Sistemas operacionais mordernos", true);

        System.out.println(sistemas_operacionais.getExibirInfo());

        sistemas_operacionais.pegarEmprestado();

        sistemas_operacionais.devolverLivro();

    }
}
