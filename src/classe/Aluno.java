package classe;

public class Aluno {
	    private String nome;
	    
	    private int idade;
	    
	    private String matricula;

	    public Aluno(String nome, int idade, String matricula) {

	        this.nome = nome;
	        this.idade = idade;
	        this.matricula = matricula;

	    }

	    public void mostrarAluno() {

	        System.out.println("Nome: " + nome);
	        System.out.println("Idade: " + idade);
	        System.out.println("Matrícula: " + matricula);

	    }
}
