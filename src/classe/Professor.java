package classe;

public class Professor {

	    private String nome;
	    private String materia;

	    public Professor(String nome, String materia) {

	        this.nome = nome;
	        this.materia = materia;

	    }

	    public void mostrarProfessor() {

	        System.out.println("Professor: " + nome);
	        System.out.println("Matéria: " + materia);

	    }

}
