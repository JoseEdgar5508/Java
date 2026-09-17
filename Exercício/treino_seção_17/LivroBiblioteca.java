package Exercício.treino_seção_17;

public class LivroBiblioteca {

    private String autor;
    private String titulo;
    private boolean disponivel;

    public LivroBiblioteca(String autor, String titulo, boolean disponivel){
        this.autor = autor;
        this.titulo = titulo;
        this.disponivel = disponivel;
    }

    public String getExibirInfo(){
        return "O autor é " + this.getAutor() + ", o titulo é " + this.getTitulo() + " e disponivel " + this.getDisponivel();
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public boolean getDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public void pegarEmprestado(){
        if(disponivel){
            disponivel = false;
            System.out.println("Você pegou o livro " + this.getTitulo());
        } else{
            System.out.println("Lamentamos mas o livro " + this.getTitulo() + " não está disponivel");
        }
    }

    public void devolverLivro(){
        if(!disponivel){
            disponivel = true;
            System.out.println("Você devolveu o livro " + this.getTitulo() + ", obrigado");
        } else{
            System.out.println("o livro " + this.getTitulo() + " já foi devolvido");
        }
    }
    
}
